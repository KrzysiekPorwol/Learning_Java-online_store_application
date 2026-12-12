package shop.domain.products.option.impl;

import shop.domain.products.option.ProductConfiguration;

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
