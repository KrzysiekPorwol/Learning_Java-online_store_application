package shop.mapper;

import org.junit.jupiter.api.Test;
import shop.domain.order.Order;
import shop.domain.order.OrderLine;
import shop.domain.order.Status;
import shop.domain.user.Address;
import shop.dto.OrderDto;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertAll;

class OrderMapperTest {

  private static final Instant PLACED_AT = Instant.parse("2026-12-15T10:00:00Z");
  private static final OrderLine LINE =
      new OrderLine(1L, "Dell", "CPU - i7 | RAM - 32 GB", new BigDecimal("5300"), 2);

  private final Order order =
      Order.of("krzysztof@x.pl", "Krzysztof Ibisz", new Address("Radlin", "Sosnowa"), List.of(LINE), PLACED_AT);

  @Test
  void shouldMapAllFields() {
    OrderDto dto = OrderMapper.toDto(order);

    assertAll(
        () -> assertThat(dto.userName()).isEqualTo("Krzysztof Ibisz"),
        () -> assertThat(dto.items()).containsExactly(LINE),
        () -> assertThat(dto.totalPrice()).isEqualByComparingTo("10600"),
        () -> assertThat(dto.status()).isEqualTo(Status.NEW),
        () -> assertThat(dto.placedAt()).isEqualTo(PLACED_AT)
    );
  }
}
