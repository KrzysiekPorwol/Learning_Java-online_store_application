package shop.service.discount;

import shop.validation.Validator;

import java.math.BigDecimal;

public record DiscountTier(BigDecimal threshold, BigDecimal percent) {

  public DiscountTier {
    Validator.requireGreaterThan(threshold, BigDecimal.ZERO, "threshold");
    Validator.requireGreaterThan(percent, BigDecimal.ZERO, "percent");
  }
}
