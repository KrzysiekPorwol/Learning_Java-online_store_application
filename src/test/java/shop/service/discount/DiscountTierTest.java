package shop.service.discount;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import shop.exception.ValidationException;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

class DiscountTierTest {

  @ParameterizedTest
  @CsvSource({
      "0, 10",
      "-1, 10",
      "5000, 0",
      "5000, -10"
  })
  void shouldThrowWhenThresholdOrPercentIsNotPositive(BigDecimal threshold, BigDecimal percent) {
    assertThatThrownBy(() -> new DiscountTier(threshold, percent))
        .isInstanceOf(ValidationException.class);
  }
}
