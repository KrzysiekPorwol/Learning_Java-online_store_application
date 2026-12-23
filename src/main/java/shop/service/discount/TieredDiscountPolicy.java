package shop.service.discount;

import lombok.RequiredArgsConstructor;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Comparator;
import java.util.List;

/**
 * Percentage discount that depends on the value of the purchase.
 *
 * <p>Discounts do not add up: if more than one tier matches, only the one with the highest
 * percent applies. The order of the tiers on the list does not matter.
 */
@RequiredArgsConstructor
public class TieredDiscountPolicy implements DiscountPolicy {

  private static final BigDecimal ONE_HUNDRED = BigDecimal.valueOf(100);

  private final List<DiscountTier> tiers;

  @Override
  public BigDecimal discountFor(BigDecimal subtotal) {
    return tiers.stream()
        .filter(tier -> subtotal.compareTo(tier.threshold()) >= 0)
        .max(Comparator.comparing(DiscountTier::percent))
        .map(tier -> percentOf(subtotal, tier.percent()))
        .orElse(BigDecimal.ZERO);
  }

  private static BigDecimal percentOf(BigDecimal amount, BigDecimal percent) {
    return amount.multiply(percent).divide(ONE_HUNDRED, 2, RoundingMode.HALF_UP);
  }
}
