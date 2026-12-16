package shop.service.orderService.impl;

import lombok.RequiredArgsConstructor;
import shop.domain.cart.Cart;
import shop.domain.order.Order;
import shop.domain.order.OrderLine;
import shop.domain.product.Product;
import shop.domain.user.Address;
import shop.domain.user.User;
import shop.dto.OrderDto;
import shop.exception.EmptyCartException;
import shop.exception.UserNotFoundException;
import shop.mapper.OrderMapper;
import shop.repository.cartRepository.CartRepository;
import shop.repository.orderRepository.OrderRepository;
import shop.repository.userRepository.UserRepository;
import shop.service.orderService.OrderService;

import java.time.Clock;
import java.time.Instant;
import java.util.List;
import java.util.Optional;

@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {

  private final OrderRepository orderRepository;
  private final UserRepository userRepository;
  private final CartRepository cartRepository;
  private final Clock clock;

  @Override
  public OrderDto placeOrder(String email) {
    User user = userRepository.findByEmail(email).orElseThrow(() -> new UserNotFoundException(email));
    Cart cart = cartRepository.findByEmail(email).orElseThrow(EmptyCartException::new);
    if (cart.getCartItems().isEmpty()) {
      throw new EmptyCartException();
    }

    String userName = user.getName();
    Address address = user.getAddress();
    List<OrderLine> orderLines = cart.getCartItems().stream().map(OrderLine::from).toList();
    Order order = Order.of(email, userName, address, orderLines, Instant.now(clock));

    orderRepository.save(order);
    cart.clearCart();
    cartRepository.save(email, cart);

    return OrderMapper.toDto(order);
  }
}
