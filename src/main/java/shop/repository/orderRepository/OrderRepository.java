package shop.repository.orderRepository;

import shop.domain.order.Order;

import java.util.List;

public interface OrderRepository {

  void save(Order order);

  List<Order> findOrdersByEmail(String email);

  List<Order> findNewOrders();
}
