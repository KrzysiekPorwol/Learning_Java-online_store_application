package shop.service.orderService;

import shop.dto.OrderDto;

import java.util.List;

public interface OrderService {

  OrderDto placeOrder(String email);

  List<OrderDto> findOrdersByEmail(String email);

  List<OrderDto> processOrders();
}
