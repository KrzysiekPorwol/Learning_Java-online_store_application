package shop.repository.orderRepository;

import shop.domain.order.Order;

public interface OrderRepository {

  void save(Order order);
}

