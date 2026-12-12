package shop.domain.products.option;

import java.math.BigDecimal;

public interface ProductConfiguration {
  BigDecimal surcharge();
  String description();
}
