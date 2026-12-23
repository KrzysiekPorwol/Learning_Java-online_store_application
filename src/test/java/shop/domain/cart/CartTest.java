package shop.domain.cart;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import shop.domain.product.Laptop;
import shop.domain.product.Product;
import shop.domain.product.option.Color;
import shop.domain.product.option.Cpu;
import shop.domain.product.option.Ram;
import shop.domain.product.option.impl.LaptopConfiguration;

import java.math.BigDecimal;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertAll;

class CartTest {

  private static final LaptopConfiguration I7_CONFIGURATION = new LaptopConfiguration(Cpu.I7, Ram.GB_16, Color.BLACK);
  private static final LaptopConfiguration I9_CONFIGURATION = new LaptopConfiguration(Cpu.I9, Ram.GB_16, Color.BLACK);

  // STATIC - TAKI SAM NIEZMIENNY DO KAZDEGO TESTU, A BEZ STATIC TWORZY SIE NA NOWO DO KAZDEGO TESTU
//  private final Cart cart = new Cart();
//  private Product laptop;
//
//  @BeforeEach
//  void setUp() {
//    laptop = Laptop.of("Dell", new BigDecimal("100"), 5);
//    laptop.assignId(1L);
//  }

  private final Product laptop = Laptop.of("Dell", new BigDecimal("100"), 5);
  private final Cart cart = new Cart();

  @BeforeEach
  void setUp() {
    laptop.assignId(1L);
  }

  @Test
  void shouldAddNewItemToEmptyCart() {
    cart.addProduct(CartItem.of(laptop, I7_CONFIGURATION, 1));

    List<CartItem> items = cart.getCartItems();

    assertAll(
        () -> assertThat(items).hasSize(1),
        () -> assertThat(items.getFirst().product()).isEqualTo(laptop),
        () -> assertThat(items.getFirst().productConfiguration()).isEqualTo(I7_CONFIGURATION),
        () -> assertThat(items.getFirst().quantity()).isEqualTo(1)
    );
  }

  @Test
  void shouldMergeQuantityWhenSameProductAndConfigurationIsAdded() {
    cart.addProduct(CartItem.of(laptop, I7_CONFIGURATION, 1));

    cart.addProduct(CartItem.of(laptop, I7_CONFIGURATION, 5));

    List<CartItem> items = cart.getCartItems();
    assertAll(
        () -> assertThat(items).hasSize(1),
        () -> assertThat(items.getFirst().quantity()).isEqualTo(6)
    );
  }

  @Test
  void shouldKeepSeparateItemsWhenConfigurationDiffers() {
    cart.addProduct(CartItem.of(laptop, I7_CONFIGURATION, 1));

    cart.addProduct(CartItem.of(laptop, I9_CONFIGURATION, 1));

    List<CartItem> items = cart.getCartItems();
    assertAll(
        () -> assertThat(items).hasSize(2),
        () -> assertThat(items.get(0).productConfiguration()).isEqualTo(I7_CONFIGURATION),
        () -> assertThat(items.get(1).productConfiguration()).isEqualTo(I9_CONFIGURATION)
    );
  }

  @Test
  void shouldReturnZeroQuantityWhenProductIsNotInCart() {
    int quantity = cart.quantityOf(1L);

    assertThat(quantity).isZero();
  }

  @Test
  void shouldSumQuantityOfProductAcrossConfigurations() {
    Product otherLaptop = Laptop.of("Lenovo", new BigDecimal("200"), 5);
    otherLaptop.assignId(2L);
    cart.addProduct(CartItem.of(laptop, I7_CONFIGURATION, 3));
    cart.addProduct(CartItem.of(laptop, I9_CONFIGURATION, 2));
    cart.addProduct(CartItem.of(otherLaptop, I7_CONFIGURATION, 4));

    int quantity = cart.quantityOf(1L);

    assertThat(quantity).isEqualTo(5);
  }

  @Test
  void shouldRemoveItemAtGivenIndex() {
    cart.addProduct(CartItem.of(laptop, I7_CONFIGURATION, 1));
    cart.addProduct(CartItem.of(laptop, I9_CONFIGURATION, 1));

    cart.removeItem(0);

    List<CartItem> items = cart.getCartItems();
    assertAll(
        () -> assertThat(items).hasSize(1),
        () -> assertThat(items.getFirst().productConfiguration()).isEqualTo(I9_CONFIGURATION)
    );
  }

  @Test
  void shouldCalculateTotalWithSurcharges() {
    cart.addProduct(CartItem.of(laptop, I7_CONFIGURATION, 2));

    BigDecimal total = cart.total();

    //ByComparingto bo patrzy na ilosc miejsc po przecinku, bez tego jest to kruche
    assertThat(total).isEqualByComparingTo(new BigDecimal("2800"));
  }
}
