package shop.mapper;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import shop.domain.order.Order;
import shop.dto.OrderDto;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public final class OrderMapper {

  public static OrderDto toDto(Order order) {
    return new OrderDto(
        order.getUserName(),
        order.getItems(),
        order.getTotalPrice(),
        order.getPlacedAt()
        );
  }
}
