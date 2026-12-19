package shop.mapper;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import shop.domain.order.Order;
import shop.domain.order.OrderLine;
import shop.domain.user.Address;
import shop.dto.OrderDto;
import shop.repository.json.AddressJson;
import shop.repository.json.OrderJson;
import shop.repository.json.OrderLineJson;

import java.util.List;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public final class OrderMapper {

  public static OrderDto toDto(Order order) {
    return new OrderDto(
        order.getUserName(),
        order.getItems(),
        order.getTotalPrice(),
        order.getStatus(),
        order.getPlacedAt()
    );
  }

  public static OrderJson toJson(Order order) {
    return new OrderJson(
        order.getId(),
        order.getStatus(),
        order.getUserEmail(),
        order.getUserName(),
        new AddressJson(order.getAddress().getCity(), order.getAddress().getStreet()),
        toOrderLineJson(order.getItems()),
        order.getTotalPrice(),
        order.getPlacedAt()
    );
  }

  public static Order fromJson(OrderJson orderJson) {
    return Order.restore(
        orderJson.id(),
        orderJson.status(),
        orderJson.userEmail(),
        orderJson.userName(),
        new Address(orderJson.address().city(), orderJson.address().street()),
        fromOrderLineJson(orderJson.items()),
        orderJson.totalPrice(),
        orderJson.placedAt()
    );
  }

  private static List<OrderLine> fromOrderLineJson(List<OrderLineJson> orderLinesJson) {
    return orderLinesJson.stream()
        .map(
            orderLineJson ->
                new OrderLine(
                    orderLineJson.productId(),
                    orderLineJson.productName(),
                    orderLineJson.configurationDescription(),
                    orderLineJson.unitPrice(),
                    orderLineJson.quantity()))
        .toList();
  }

  private static List<OrderLineJson> toOrderLineJson(List<OrderLine> orderLines) {
    return orderLines.stream()
        .map(
            orderLine ->
                new OrderLineJson(
                    orderLine.productId(),
                    orderLine.productName(),
                    orderLine.configurationDescription(),
                    orderLine.unitPrice(),
                    orderLine.quantity()))
        .toList();
  }
}
