package shop.service.orderService;

import shop.dto.OrderDto;

import java.util.List;
import java.util.concurrent.CompletableFuture;

public interface OrderService {

  OrderDto placeOrder(String email);

  List<OrderDto> findOrdersByEmail(String email);

  List<CompletableFuture<OrderDto>> processOrders();
}
