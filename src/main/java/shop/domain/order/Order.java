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

/**
 * An order placed by a customer.
 *
 * <p>Keeps a copy of the customer's data, products and prices from the moment of purchase,
 * so later changes in the shop do not affect it. The status can change only in the order
 * defined by {@link Status#canMoveTo(Status)}.
 */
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

  /**
   * Creates a new order with status NEW and no id. The repository assigns the id on the first save.
   *
   * @param email      email of the customer
   * @param name       name of the customer
   * @param address    address of the customer
   * @param items      ordered items, at least one
   * @param totalPrice final price after the discount; it is not calculated from the items
   * @param placedAt   moment of the purchase
   * @return the new order
   * @throws shop.exception.ValidationException if the email, name, items or price are invalid
   */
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

  /**
   * Recreates an order that was saved before, together with its id, status and invoice.
   *
   * <p>The data is not validated again and the price is taken as it was saved,
   * so the discount is never applied twice.
   *
   * @param id         id assigned on the first save
   * @param status     saved status
   * @param email      email of the customer
   * @param name       name of the customer
   * @param address    address of the customer
   * @param items      ordered items
   * @param totalPrice saved final price
   * @param placedAt   moment of the purchase
   * @param invoice    invoice of the order, or null if it was not issued yet
   * @return the recreated order
   */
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

  /**
   * Moves the order to the next status.
   *
   * @param newStatus status to set
   * @throws shop.exception.InvalidStatusException if the order cannot move to this status
   */
  public void changeStatus(Status newStatus) {
    if (newStatus == null) {
      throw new IllegalArgumentException("status cannot be null");
    }
    if (!status.canMoveTo(newStatus)) {
      throw new InvalidStatusException("cannot change from " + status + " to " + newStatus);
    }
    status = newStatus;
  }

  /**
   * Issues the invoice. Possible only once and only for a completed order.
   *
   * @param dateOfIssue moment of issuing the invoice
   * @throws shop.exception.InvalidStatusException if the order is not completed
   * @throws IllegalStateException if the order already has an invoice
   */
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
