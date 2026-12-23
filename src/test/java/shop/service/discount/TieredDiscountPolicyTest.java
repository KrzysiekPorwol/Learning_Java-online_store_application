package shop.service.discount;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.math.BigDecimal;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class TieredDiscountPolicyTest {

  private static final DiscountTier FIVE_PERCENT = new DiscountTier(new BigDecimal("2000"), new BigDecimal("5"));
  private static final DiscountTier TEN_PERCENT = new DiscountTier(new BigDecimal("5000"), new BigDecimal("10"));

  @ParameterizedTest
  @CsvSource({
      "0, 0",
      "4999.99, 0",
      "5000, 500",
      "5000.05, 500.01",
      "6000, 600"
  })
  void shouldCalculateDiscountForSingleTier(BigDecimal subtotal, BigDecimal expectedDiscount) {
    DiscountPolicy policy = new TieredDiscountPolicy(List.of(TEN_PERCENT));

    BigDecimal discount = policy.discountFor(subtotal);

    assertThat(discount).isEqualByComparingTo(expectedDiscount);
  }

  @ParameterizedTest
  @CsvSource({
      "1999.99, 0",
      "2000, 100",
      "4000, 200",
      "6000, 600"
  })
  void shouldApplyOnlyHighestDiscountWhenManyTiersMatch(BigDecimal subtotal, BigDecimal expectedDiscount) {
    DiscountPolicy policy = new TieredDiscountPolicy(List.of(TEN_PERCENT, FIVE_PERCENT));

    BigDecimal discount = policy.discountFor(subtotal);

    assertThat(discount).isEqualByComparingTo(expectedDiscount);
  }

  @Test
  void shouldReturnZeroWhenThereAreNoTiers() {
    DiscountPolicy policy = new TieredDiscountPolicy(List.of());

    BigDecimal discount = policy.discountFor(new BigDecimal("6000"));

    assertThat(discount).isEqualByComparingTo(BigDecimal.ZERO);
  }
}
