package shop.domain.config;

import java.math.BigDecimal;

public interface ProductConfiguration {
  BigDecimal surcharge();
  String description();
}
