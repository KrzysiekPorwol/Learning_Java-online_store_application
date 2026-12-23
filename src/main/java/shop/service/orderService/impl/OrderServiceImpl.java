package shop.service.orderService.impl;

import lombok.RequiredArgsConstructor;
import shop.domain.cart.Cart;
import shop.domain.order.Order;
import shop.domain.order.OrderLine;
import shop.domain.order.Status;
import shop.domain.user.User;
import shop.dto.OrderDto;
import shop.exception.EmptyCartException;
import shop.exception.UserNotFoundException;
import shop.mapper.OrderMapper;
import shop.repository.cartRepository.CartRepository;
import shop.repository.orderRepository.OrderRepository;
import shop.repository.userRepository.UserRepository;
import shop.service.discount.DiscountPolicy;
import shop.service.orderService.OrderService;
import shop.service.productService.InventoryService;

import java.math.BigDecimal;
import java.time.Clock;
import java.time.Instant;
import java.util.List;
import java.util.concurrent.CompletableFuture;

@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {

  private final OrderRepository orderRepository;
  private final UserRepository userRepository;
  private final CartRepository cartRepository;
  private final InventoryService inventoryService;
  private final DiscountPolicy discountPolicy;
  private final Clock clock;

  @Override
  public OrderDto placeOrder(String email) {
    User user = userRepository.findByEmail(email).orElseThrow(() -> new UserNotFoundException(email));
    Cart cart = cartRepository.findByEmail(email).orElseThrow(EmptyCartException::new);
    if (cart.getCartItems().isEmpty()) {
      throw new EmptyCartException();
    }

    List<OrderLine> orderLines = cart.getCartItems().stream().map(OrderLine::from).toList();
    BigDecimal subtotal = cart.total();
    BigDecimal totalPrice = subtotal.subtract(discountPolicy.discountFor(subtotal));
    Order order = Order.of(email, user.getName(), user.getAddress(), orderLines, totalPrice, Instant.now(clock));

    inventoryService.reserve(orderLines);
    orderRepository.save(order);
    cart.clearCart();
    cartRepository.save(email, cart);

    return OrderMapper.toDto(order);
  }

  @Override
  public List<OrderDto> findOrdersByEmail(String email) {
    List<Order> orders = orderRepository.findOrdersByEmail(email);
    return orders.stream().map(OrderMapper::toDto).toList();
  }

  @Override
  public List<CompletableFuture<OrderDto>> processOrders() {
    List<Order> orders = orderRepository.findNewOrders();

    orders.forEach(order -> {
      order.changeStatus(Status.PROCESSING);
      orderRepository.save(order);
    });

    return orders.stream()
        .map(order -> CompletableFuture.supplyAsync(() -> {
          order.changeStatus(Status.COMPLETED);
          order.issueAnInvoice(Instant.now(clock));
          orderRepository.save(order);
          return OrderMapper.toDto(order);
        }))
        .toList();
  }
}
