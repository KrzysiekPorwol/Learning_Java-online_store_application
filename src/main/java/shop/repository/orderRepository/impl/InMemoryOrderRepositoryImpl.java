package shop.repository.orderRepository.impl;

import shop.domain.order.Order;
import shop.domain.order.Status;
import shop.repository.orderRepository.OrderRepository;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

public class InMemoryOrderRepositoryImpl implements OrderRepository {

  private final Map<Long, Order> orders = new HashMap<>();
  private final AtomicLong nextId = new AtomicLong(1);

  @Override
  public void save(Order order) {
    if (order == null) {
      throw new IllegalArgumentException("order cannot be null");
    }
    if (order.getId() == null) {
      order.assignId(nextId.getAndIncrement());
    }
    orders.put(order.getId(), order);
  }

  @Override
  public List<Order> findNewOrders() {
    return orders.values().stream().filter(order -> order.getStatus().equals(Status.NEW)).toList();
  }

  @Override
  public List<Order> findOrdersByEmail(String email) {
    return orders.values()
        .stream()
        .filter(order -> order.getUserEmail().equals(email))
        .toList();
  }
}
