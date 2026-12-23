package shop.service.cartService.impl;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Captor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import shop.domain.cart.Cart;
import shop.domain.cart.CartItem;
import shop.domain.product.Laptop;
import shop.domain.product.Product;
import shop.domain.product.option.Color;
import shop.domain.product.option.Cpu;
import shop.domain.product.option.Ram;
import shop.domain.product.option.impl.LaptopConfiguration;
import shop.dto.AddToCartCommand;
import shop.dto.CartDto;
import shop.exception.OutOfStockException;
import shop.exception.ProductNotFoundException;
import shop.repository.cartRepository.CartRepository;
import shop.repository.productRepository.ProductRepository;
import shop.service.discount.DiscountPolicy;

import java.math.BigDecimal;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.assertAll;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class CartServiceImplTest {

  private static final String EMAIL = "krzysztof@x.pl";
  private static final Long PRODUCT_ID = 1L;
  private static final LaptopConfiguration I7_CONFIGURATION = new LaptopConfiguration(Cpu.I7, Ram.GB_16, Color.BLACK);
  private static final LaptopConfiguration I9_CONFIGURATION = new LaptopConfiguration(Cpu.I9, Ram.GB_16, Color.BLACK);

  @Mock
  CartRepository cartRepository;
  @Mock
  ProductRepository productRepository;
  @Mock
  DiscountPolicy discountPolicy;

  @Captor
  ArgumentCaptor<Cart> cartCaptor;

  @InjectMocks
  CartServiceImpl cartService;

  private Product laptop;

  @BeforeEach
  void setUp() {
    laptop = Laptop.of("Dell", new BigDecimal("100"), 5);
    laptop.assignId(PRODUCT_ID);
  }

  @Test
  void shouldCreateCartAndSaveItWhenUserHasNoCart() {
    when(productRepository.findById(PRODUCT_ID)).thenReturn(Optional.of(laptop));
    when(cartRepository.findByEmail(EMAIL)).thenReturn(Optional.empty());

    cartService.addProduct(EMAIL, new AddToCartCommand(PRODUCT_ID, 2, I7_CONFIGURATION));

    verify(cartRepository).save(eq(EMAIL), cartCaptor.capture());
    Cart savedCart = cartCaptor.getValue();
    assertAll(
        () -> assertThat(savedCart.getCartItems()).hasSize(1),
        () -> assertThat(savedCart.quantityOf(PRODUCT_ID)).isEqualTo(2)
    );
  }

  @Test
  void shouldThrowAndNotSaveWhenProductDoesNotExist() {
    when(productRepository.findById(PRODUCT_ID)).thenReturn(Optional.empty());

    assertThatThrownBy(() -> cartService.addProduct(EMAIL, new AddToCartCommand(PRODUCT_ID, 1, I7_CONFIGURATION)))
        .isInstanceOf(ProductNotFoundException.class);
    verify(cartRepository, never()).save(anyString(), any());
  }

  @Test
  void shouldAddItemWhenQuantityEqualsStock() {
    when(productRepository.findById(PRODUCT_ID)).thenReturn(Optional.of(laptop));
    when(cartRepository.findByEmail(EMAIL)).thenReturn(Optional.empty());

    cartService.addProduct(EMAIL, new AddToCartCommand(PRODUCT_ID, 5, I7_CONFIGURATION));

    verify(cartRepository).save(eq(EMAIL), cartCaptor.capture());
    assertThat(cartCaptor.getValue().quantityOf(PRODUCT_ID)).isEqualTo(5);
  }

  @Test
  void shouldThrowAndNotSaveWhenQuantityExceedsStock() {
    when(productRepository.findById(PRODUCT_ID)).thenReturn(Optional.of(laptop));
    when(cartRepository.findByEmail(EMAIL)).thenReturn(Optional.empty());

    assertThatThrownBy(() -> cartService.addProduct(EMAIL, new AddToCartCommand(PRODUCT_ID, 6, I7_CONFIGURATION)))
        .isInstanceOf(OutOfStockException.class);
    verify(cartRepository, never()).save(anyString(), any());
  }

  @Test
  void shouldThrowAndKeepCartWhenQuantityInCartPlusNewExceedsStock() {
    Cart cart = new Cart();
    cart.addProduct(CartItem.of(laptop, I7_CONFIGURATION, 3));
    when(productRepository.findById(PRODUCT_ID)).thenReturn(Optional.of(laptop));
    when(cartRepository.findByEmail(EMAIL)).thenReturn(Optional.of(cart));

    assertThatThrownBy(() -> cartService.addProduct(EMAIL, new AddToCartCommand(PRODUCT_ID, 3, I9_CONFIGURATION)))
        .isInstanceOf(OutOfStockException.class);
    assertAll(
        () -> assertThat(cart.getCartItems()).hasSize(1),
        () -> assertThat(cart.quantityOf(PRODUCT_ID)).isEqualTo(3)
    );
    verify(cartRepository, never()).save(anyString(), any());
  }

  @Test
  void shouldRemoveItemAndSaveCart() {
    Cart cart = new Cart();
    cart.addProduct(CartItem.of(laptop, I7_CONFIGURATION, 1));
    cart.addProduct(CartItem.of(laptop, I9_CONFIGURATION, 1));
    when(cartRepository.findByEmail(EMAIL)).thenReturn(Optional.of(cart));

    cartService.removeItem(EMAIL, 0);

    verify(cartRepository).save(EMAIL, cart);
    assertAll(
        () -> assertThat(cart.getCartItems()).hasSize(1),
        () -> assertThat(cart.getCartItems().getFirst().productConfiguration()).isEqualTo(I9_CONFIGURATION)
    );
  }

  @Test
  void shouldShowDiscountForCartTotal() {
    Cart cart = new Cart();
    cart.addProduct(CartItem.of(laptop, I7_CONFIGURATION, 4));
    when(cartRepository.findByEmail(EMAIL)).thenReturn(Optional.of(cart));
    when(discountPolicy.discountFor(new BigDecimal("5600"))).thenReturn(new BigDecimal("560.00"));

    CartDto cartDto = cartService.findByEmail(EMAIL);

    assertAll(
        () -> assertThat(cartDto.subtotal()).isEqualByComparingTo("5600"),
        () -> assertThat(cartDto.discount()).isEqualByComparingTo("560"),
        () -> assertThat(cartDto.total()).isEqualByComparingTo("5040")
    );
  }

  @Test
  void shouldReturnEmptyCartWhenUserHasNoCart() {
    when(cartRepository.findByEmail(EMAIL)).thenReturn(Optional.empty());
    when(discountPolicy.discountFor(BigDecimal.ZERO)).thenReturn(BigDecimal.ZERO);

    CartDto cartDto = cartService.findByEmail(EMAIL);

    assertAll(
        () -> assertThat(cartDto.items()).isEmpty(),
        () -> assertThat(cartDto.total()).isEqualByComparingTo(BigDecimal.ZERO)
    );
  }
}
