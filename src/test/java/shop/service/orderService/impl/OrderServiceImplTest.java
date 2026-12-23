package shop.service.orderService.impl;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import shop.domain.cart.Cart;
import shop.domain.cart.CartItem;
import shop.domain.order.Order;
import shop.domain.order.OrderLine;
import shop.domain.order.Status;
import shop.domain.product.Laptop;
import shop.domain.product.Product;
import shop.domain.product.option.Color;
import shop.domain.product.option.Cpu;
import shop.domain.product.option.Ram;
import shop.domain.product.option.impl.LaptopConfiguration;
import shop.domain.user.Address;
import shop.domain.user.User;
import shop.dto.OrderDto;
import shop.repository.cartRepository.CartRepository;
import shop.repository.orderRepository.OrderRepository;
import shop.repository.userRepository.UserRepository;
import shop.service.discount.DiscountPolicy;
import shop.service.productService.InventoryService;

import java.math.BigDecimal;
import java.time.Clock;
import java.time.Instant;
import java.time.ZoneOffset;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class OrderServiceImplTest {

  private static final Instant NOW = Instant.parse("2026-12-15T10:00:00Z");
  private static final Address ADDRESS = new Address("Radlin", "Sosnowa");
  private static final OrderLine LINE =
      new OrderLine(1L, "Dell", "CPU - i7 | RAM - 32 GB", new BigDecimal("5300"), 1);

  private static final BigDecimal TOTAL_PRICE = new BigDecimal("4770");

  private final Order firstOrder = Order.of("krzysztof@x.pl", "Krzysztof Ibisz", ADDRESS, List.of(LINE), TOTAL_PRICE, NOW);
  private final Order secondOrder = Order.of("krzysztof@x.pl", "Krzysztof Ibisz", ADDRESS, List.of(LINE), TOTAL_PRICE, NOW);

  @Mock
  OrderRepository orderRepository;
  @Mock
  UserRepository userRepository;
  @Mock
  CartRepository cartRepository;
  @Mock
  InventoryService inventoryService;
  @Mock
  DiscountPolicy discountPolicy;

  OrderServiceImpl orderService;

  @BeforeEach
  void setUp() {
    orderService = new OrderServiceImpl(
        orderRepository, userRepository, cartRepository, inventoryService, discountPolicy,
        Clock.fixed(NOW, ZoneOffset.UTC));
  }

  @Test
  void shouldSaveOrderWithPriceReducedByDiscount() {
    String email = "krzysztof@x.pl";
    LaptopConfiguration configuration = new LaptopConfiguration(Cpu.I7, Ram.GB_16, Color.BLACK);
    Product laptop = Laptop.of("Dell", new BigDecimal("6000").subtract(configuration.surcharge()), 5);
    laptop.assignId(1L);
    Cart cart = new Cart();
    cart.addProduct(CartItem.of(laptop, configuration));
    when(userRepository.findByEmail(email))
        .thenReturn(Optional.of(User.of("Krzysztof Ibisz", email, "Radlin", "Sosnowa")));
    when(cartRepository.findByEmail(email)).thenReturn(Optional.of(cart));
    when(discountPolicy.discountFor(new BigDecimal("6000"))).thenReturn(new BigDecimal("600.00"));

    OrderDto result = orderService.placeOrder(email);

    ArgumentCaptor<Order> savedOrder = ArgumentCaptor.forClass(Order.class);
    verify(orderRepository).save(savedOrder.capture());
    assertThat(savedOrder.getValue().getTotalPrice()).isEqualByComparingTo("5400");
    assertThat(result.totalPrice()).isEqualByComparingTo("5400");
  }

  @Test
  void shouldCompleteAndSaveAllNewOrders() {
    when(orderRepository.findNewOrders()).thenReturn(List.of(firstOrder, secondOrder));

    List<OrderDto> result = orderService.processOrders().stream()
        .map(CompletableFuture::join)
        .toList();

    assertThat(result).extracting(OrderDto::status).containsExactly(Status.COMPLETED, Status.COMPLETED);
    verify(orderRepository, times(2)).save(firstOrder);
    verify(orderRepository, times(2)).save(secondOrder);
  }

  @Test
  void shouldReturnEmptyListAndSaveNothingWhenThereAreNoNewOrders() {
    when(orderRepository.findNewOrders()).thenReturn(List.of());

    List<CompletableFuture<OrderDto>> result = orderService.processOrders();

    assertThat(result).isEmpty();
    verify(orderRepository, never()).save(any());
  }

  @Test
  void shouldIssueInvoiceWithCurrentDateWhenOrderIsProcessed() {
    when(orderRepository.findNewOrders()).thenReturn(List.of(firstOrder));

    List<OrderDto> result = orderService.processOrders().stream()
        .map(CompletableFuture::join)
        .toList();

    assertThat(result.getFirst().invoice().id()).isNotNull();
    assertThat(result.getFirst().invoice().dateOfIssue()).isEqualTo(NOW);
  }
}
