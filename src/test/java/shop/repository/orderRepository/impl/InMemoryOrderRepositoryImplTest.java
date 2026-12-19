package shop.repository.orderRepository.impl;

import org.junit.jupiter.api.Test;
import org.mockito.internal.matchers.Or;
import shop.domain.order.Order;
import shop.domain.order.OrderLine;
import shop.domain.order.Status;
import shop.domain.user.Address;
import shop.repository.orderRepository.OrderRepository;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.assertAll;

class InMemoryOrderRepositoryImplTest {

  private static final String KRZYSZTOF_EMAIL = "krzysztof@x.pl";
  private static final String MAKS_EMAIL = "maks1o@x.pl";

  private final OrderRepository repository = new InMemoryOrderRepositoryImpl();

  @Test
  void shouldAssignNextIdToEachNewOrder() {
    Order first = orderOf(KRZYSZTOF_EMAIL);
    Order second = orderOf(KRZYSZTOF_EMAIL);

    repository.save(first);
    repository.save(second);

    assertAll(
        () -> assertThat(first.getId()).isEqualTo(1L),
        () -> assertThat(second.getId()).isEqualTo(2L)
    );
  }

  @Test
  void shouldNotDuplicateOrderWhenSavedAgain() {
    Order order = orderOf(KRZYSZTOF_EMAIL);

    repository.save(order);
    repository.save(order);

    assertAll(
        () -> assertThat(order.getId()).isEqualTo(1L),
        () -> assertThat(repository.findOrdersByEmail(KRZYSZTOF_EMAIL)).containsExactly(order)
    );
  }

  @Test
  void shouldThrowWhenSavingNull() {
    assertThatThrownBy(() -> repository.save(null))
        .isInstanceOf(IllegalArgumentException.class);
  }

  @Test
  void shouldReturnOnlyOrdersOfGivenCustomer() {
    Order krzysztofFirst = orderOf(KRZYSZTOF_EMAIL);
    Order maks = orderOf(MAKS_EMAIL);
    Order krzysztofSecond = orderOf(KRZYSZTOF_EMAIL);
    repository.save(krzysztofFirst);
    repository.save(maks);
    repository.save(krzysztofSecond);

    List<Order> result = repository.findOrdersByEmail(KRZYSZTOF_EMAIL);

    //containsExactlyInAnyOrder - porownuje czy w kolekcji sa dokladnie takie obiekty,
    //nie bierze pod uwagae kolejnosci (tutaj to uzylem bo mamy liste, raz taka kolejnosc
    //a raz taka)
    assertThat(result).containsExactlyInAnyOrder(krzysztofFirst, krzysztofSecond);
  }

  @Test
  void shouldReturnEmptyListWhenCustomerHasNoOrders() {
    repository.save(orderOf(KRZYSZTOF_EMAIL));

    List<Order> result = repository.findOrdersByEmail(MAKS_EMAIL);

    assertThat(result).isEmpty();
  }

  private static Order orderOf(String email) {
    OrderLine line = new OrderLine(1L, "Dell", "CPU - i7 | RAM - 32 GB", new BigDecimal("5300"), 1);
    return Order.of(email, "Krzysztof Ibisz", new Address("Radlin", "Sosnowa"), List.of(line),
        Instant.parse("2026-12-16T10:00:00Z"));
  }

  @Test
  void shouldReturnOnlyOrdersWithStatusNew() {
    Order orderWithStatusNew = orderOf(KRZYSZTOF_EMAIL);
    Order orderWithStatusCompleted = orderOf(MAKS_EMAIL);

    orderWithStatusCompleted.changeStatus(Status.PROCESSING);
    orderWithStatusCompleted.changeStatus(Status.COMPLETED);

    repository.save(orderWithStatusNew);
    repository.save(orderWithStatusCompleted);

    List<Order> result = repository.findNewOrders();

    assertThat(result).isEqualTo(List.of(orderWithStatusNew));

  }
}

//@Override
//public List<Order> findNewOrders() {
//  return orders.values().stream().filter(order -> order.getStatus().equals(Status.NEW)).toList();
//}
