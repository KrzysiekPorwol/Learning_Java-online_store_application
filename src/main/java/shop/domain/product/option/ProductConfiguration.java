package shop.domain.product.option;

import java.math.BigDecimal;

public interface ProductConfiguration {
  BigDecimal surcharge();
  String description();
}
