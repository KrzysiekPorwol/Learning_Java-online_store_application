package shop.domain.order;

import lombok.AccessLevel;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import shop.domain.user.Address;
import shop.exception.InvalidStatusException;
import shop.validation.Validator;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.UUID;

@RequiredArgsConstructor(access = AccessLevel.PRIVATE)
@Getter
public class Order {

  private Long id;
  private Status status = Status.NEW;
  private final String userEmail;
  private final String userName;
  private final Address address;
  private final List<OrderLine> items;
  private final BigDecimal totalPrice;
  private final Instant placedAt;
  private Invoice invoice;

  public static Order of(String email, String name, Address address, List<OrderLine> items,
      BigDecimal totalPrice, Instant placedAt) {
    return new Order(
        Validator.validateEmail(email),
        Validator.requireNonBlank(name, "user name"),
        Validator.requireNonNull(address, "address"),
        List.copyOf(Validator.requireNonEmptyList(items, "items")),
        Validator.requireGreaterThan(totalPrice, BigDecimal.ZERO, "total price"),
        Validator.requireNonNull(placedAt, "placed at")
    );
  }

  public static Order restore(Long id, Status status, String email, String name, Address address,
      List<OrderLine> items, BigDecimal totalPrice, Instant placedAt, Invoice invoice) {
    Order order = new Order(email, name, address, List.copyOf(items), totalPrice, placedAt);
    order.assignId(id);
    order.status = status;
    order.invoice = invoice;
    return order;
  }

  public void assignId(Long id) {
    if (id == null) {
      throw new IllegalArgumentException("id cannot be null");
    }
    if (this.id != null) {
      throw new IllegalStateException("this order already has an ID");
    }
    this.id = id;
  }

  public void changeStatus(Status newStatus) {
    if (newStatus == null) {
      throw new IllegalArgumentException("status cannot be null");
    }
    if (!status.canMoveTo(newStatus)) {
      throw new InvalidStatusException("cannot change from " + status + " to " + newStatus);
    }
    status = newStatus;
  }

  public void issueAnInvoice(Instant dateOfIssue) {
    if (status != Status.COMPLETED) {
      throw new InvalidStatusException("cannot issue an invoice for an order with status " + status);
    }
    if (invoice != null) {
      throw new IllegalStateException("this order already has an invoice");
    }
    invoice = new Invoice(UUID.randomUUID(), Validator.requireNonNull(dateOfIssue, "date of issue"));
  }
}
