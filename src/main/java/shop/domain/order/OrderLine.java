package shop.domain.order;

import shop.validation.Validator;

import java.math.BigDecimal;

public record OrderLine(
    Long productId,
    String productName,
    String configurationDescription,
    BigDecimal unitPrice,
    int quantity) {

  public OrderLine {
    Validator.requireNonNull(productId, "product ID");
    Validator.requireNonNull(productName, "product name");
    Validator.requireNonNull(configurationDescription, "product configuration");
    Validator.requireAtLeast(quantity, 1, "quantity");
    Validator.requireGreaterThan(unitPrice, BigDecimal.ZERO, "unitPrice");
  }

  public BigDecimal lineTotal() {
    return unitPrice.multiply(BigDecimal.valueOf(quantity));
  }
}
