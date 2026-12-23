package shop.repository.orderRepository.impl;

import shop.domain.order.Order;
import shop.domain.order.Status;
import shop.exception.PersistenceException;
import shop.mapper.OrderMapper;
import shop.repository.json.OrderJson;
import shop.repository.orderRepository.OrderRepository;
import tools.jackson.core.JacksonException;
import tools.jackson.core.exc.JacksonIOException;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.json.JsonMapper;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

public class JsonOrderRepositoryImpl implements OrderRepository {

  private final Map<Long, Order> orders = new ConcurrentHashMap<>();
  private final AtomicLong nextId = new AtomicLong(1);
  private final Path path;
  private final JsonMapper jsonMapper;

  public JsonOrderRepositoryImpl(Path path, JsonMapper jsonMapper) {
    this.path = path;
    this.jsonMapper = jsonMapper;
    readFromFile();
  }

  @Override
  public synchronized void save(Order order) {
    if (order == null) {
      throw new IllegalArgumentException("order cannot be null");
    }
    if (order.getId() == null) {
      order.assignId(nextId.getAndIncrement());
    }
    orders.put(order.getId(), order);
    writeToFile();
  }

  @Override
  public List<Order> findOrdersByEmail(String email) {
    return orders.values()
        .stream()
        .filter(order -> order.getUserEmail().equals(email))
        .toList();
  }

  @Override
  public List<Order> findNewOrders() {
    return orders.values().stream().filter(order -> order.getStatus().equals(Status.NEW)).toList();
  }

  private void writeToFile() {
    try {
      Files.createDirectories(path.getParent());
    } catch (IOException e) {
      throw PersistenceException.createDir();
    }
    List<OrderJson> orderJsons = orders.values().stream().map(OrderMapper::toJson).toList();
    try {
      jsonMapper.writeValue(path, orderJsons);
    } catch (JacksonIOException e) {
      throw PersistenceException.writeFile("orders");
    }
  }

  private void readFromFile() {
    if (Files.notExists(path)) {
      return;
    }
    List<OrderJson> orderJsons;
    try {
      orderJsons = jsonMapper.readValue(path, new TypeReference<List<OrderJson>>() {});
    } catch (JacksonException e) {
      throw PersistenceException.readFile("orders");
    }
    List<Order> ordersFromJson = orderJsons.stream().map(OrderMapper::fromJson).toList();
    ordersFromJson.forEach(order -> orders.put(order.getId(), order));
    nextId.set(ordersFromJson.stream().mapToLong(Order::getId).max().orElse(0) + 1);
  }
}
