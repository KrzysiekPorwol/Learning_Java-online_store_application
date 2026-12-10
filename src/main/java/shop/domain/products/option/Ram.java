package shop.domain.products.option;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.math.BigDecimal;
@Getter
@RequiredArgsConstructor
public enum Ram {

  GB_8("8GB", new BigDecimal("0")),
  GB_16("16GB", new BigDecimal("500")),
  GB_32("32GB", new BigDecimal("1500"));

  private final String label;
  private final BigDecimal surcharge;
}
