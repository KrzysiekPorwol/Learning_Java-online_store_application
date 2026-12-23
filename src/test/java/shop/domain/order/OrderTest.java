package shop.domain.order;

import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import shop.domain.user.Address;
import shop.exception.InvalidStatusException;
import shop.exception.ValidationException;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

@Slf4j
class OrderTest {

  private static final String EMAIL = "test@gmail.pl";
  private static final String NAME = "Krzysztof Ibisz";
  private static final Address ADDRESS = new Address("Radlin", "Sosnowa");
  private static final Instant PLACED_AT = Instant.parse("2026-12-15T10:00:00Z");

  private static final BigDecimal TOTAL_PRICE = new BigDecimal("5300");

  private static final OrderLine LAPTOP_LINE =
      new OrderLine(1L, "Dell", "CPU - i7 | RAM - 32 GB", new BigDecimal("5300"), 1);
  private static final OrderLine PHONE_LINE =
      new OrderLine(2L, "Samsung", "Color - Black", new BigDecimal("2000"), 2);

  @Test
  void shouldKeepGivenTotalPriceInsteadOfSummingItems() {
    Order order = Order.of(EMAIL, NAME, ADDRESS, new ArrayList<>(List.of(LAPTOP_LINE, PHONE_LINE)),
        new BigDecimal("8370"), PLACED_AT);

    assertThat(order.getTotalPrice()).isEqualByComparingTo("8370");
  }

  @ParameterizedTest
  @ValueSource(strings = {"0", "-1"})
  void shouldThrowWhenTotalPriceIsNotPositive(BigDecimal totalPrice) {
    assertThatThrownBy(() -> Order.of(EMAIL, NAME, ADDRESS, List.of(LAPTOP_LINE), totalPrice, PLACED_AT))
        .isInstanceOf(ValidationException.class);
  }

  @Test
  void shouldHaveStatusNewWhenCreated() {
    Order order = Order.of(EMAIL, NAME, ADDRESS, new ArrayList<>(List.of(LAPTOP_LINE, PHONE_LINE)), TOTAL_PRICE, PLACED_AT);

    assertThat(order.getStatus()).isEqualTo(Status.NEW);
  }

  @Test
  void shouldThrowWhenListOrderLineIsEmpty() {
    assertThatThrownBy(() -> Order.of(EMAIL, NAME, ADDRESS, List.of(), TOTAL_PRICE, PLACED_AT))
        .isInstanceOf(ValidationException.class);
  }

  @Test
  void shouldNotChangeWhenOriginalListIsModified() {
    List<OrderLine> lines = new ArrayList<>(List.of(LAPTOP_LINE));
    Order order = Order.of(EMAIL, NAME, ADDRESS, lines, TOTAL_PRICE, PLACED_AT);

    lines.add(PHONE_LINE);

    assertThat(order.getItems()).isEqualTo(List.of(LAPTOP_LINE));
  }

  @Test
  void shouldMoveFromNewToProcessing() {
    Order order = Order.of(EMAIL, NAME, ADDRESS, List.of(LAPTOP_LINE), TOTAL_PRICE, PLACED_AT);

    order.changeStatus(Status.PROCESSING);

    assertThat(order.getStatus()).isEqualTo(Status.PROCESSING);
  }

  @Test
  void shouldThrowWhenMovingFromCompletedToNew() {
    Order order = Order.of(EMAIL, NAME, ADDRESS, List.of(LAPTOP_LINE), TOTAL_PRICE, PLACED_AT);
    order.changeStatus(Status.PROCESSING);
    order.changeStatus(Status.COMPLETED);

    assertThatThrownBy(() -> order.changeStatus(Status.NEW))
        .isInstanceOf(InvalidStatusException.class);
    assertThat(order.getStatus()).isEqualTo(Status.COMPLETED);
  }

  @Test
  void shouldThrowWhenIssuingInvoiceForNewOrder() {
    Order order = Order.of(EMAIL, NAME, ADDRESS, List.of(LAPTOP_LINE), TOTAL_PRICE, PLACED_AT);

    assertThatThrownBy(() -> order.issueAnInvoice(PLACED_AT))
        .isInstanceOf(InvalidStatusException.class);
    assertThat(order.getInvoice()).isNull();
  }

  @Test
  void shouldThrowAndKeepFirstInvoiceWhenIssuingSecondOne() {
    Order order = Order.of(EMAIL, NAME, ADDRESS, List.of(LAPTOP_LINE), TOTAL_PRICE, PLACED_AT);
    order.changeStatus(Status.PROCESSING);
    order.changeStatus(Status.COMPLETED);
    order.issueAnInvoice(PLACED_AT);
    Invoice firstInvoice = order.getInvoice();

    assertThatThrownBy(() -> order.issueAnInvoice(PLACED_AT))
        .isInstanceOf(IllegalStateException.class);
    assertThat(order.getInvoice()).isEqualTo(firstInvoice);
  }
}
