package shop.service.discount;

import shop.validation.Validator;

import java.math.BigDecimal;

/**
 * A single discount, for example 10% from 5000 PLN.
 *
 * @param threshold lowest amount that gets the discount (inclusive)
 * @param percent   size of the discount in percent, for example 10 for 10%
 */
public record DiscountTier(BigDecimal threshold, BigDecimal percent) {

  public DiscountTier {
    Validator.requireGreaterThan(threshold, BigDecimal.ZERO, "threshold");
    Validator.requireGreaterThan(percent, BigDecimal.ZERO, "percent");
  }
}
