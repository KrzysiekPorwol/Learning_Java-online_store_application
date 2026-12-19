package shop.dto;

import shop.domain.order.Invoice;
import shop.domain.order.OrderLine;
import shop.domain.order.Status;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.List;

public record OrderDto(
    String userName,
    List<OrderLine> items,
    BigDecimal totalPrice,
    Status status,
    Instant placedAt,
    Invoice invoice
) {

  private static final DateTimeFormatter DATE_FORMAT =
      DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm").withZone(ZoneId.of("Europe/Warsaw"));

  @Override
  public String toString() {
    String order = String.format("%s   %-20s %10.2f PLN   %s",
        DATE_FORMAT.format(placedAt), userName, totalPrice, status.getDescription());
    if (invoice == null) {
      return order;
    }
    return order + String.format("%n    Invoice %s, issued %s",
        invoice.id(), DATE_FORMAT.format(invoice.dateOfIssue()));
  }
}
