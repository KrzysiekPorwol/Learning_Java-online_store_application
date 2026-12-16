package shop.service.orderService;

import shop.dto.OrderDto;

public interface OrderService {

  OrderDto placeOrder(String email);

}
