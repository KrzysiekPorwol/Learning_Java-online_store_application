package shop.domain.product.option.impl;

import shop.domain.product.option.ProductConfiguration;

import java.math.BigDecimal;

public record ElectronicConfiguration() implements ProductConfiguration {

  @Override
  public BigDecimal surcharge() {
    return new BigDecimal("0");
  }

  @Override
  public String description() {
    return "Configuration: not applicable";
  }

}
