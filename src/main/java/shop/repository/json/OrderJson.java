package shop.repository.json;

import shop.domain.order.Status;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;

public record OrderJson(
    Long id,
    Status status,
    String userEmail,
    String userName,
    AddressJson address,
    List<OrderLineJson> items,
    BigDecimal totalPrice,
    Instant placedAt,
    InvoiceJson invoice
) {
}
