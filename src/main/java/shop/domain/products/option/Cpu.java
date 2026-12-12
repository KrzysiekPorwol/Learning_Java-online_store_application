package shop.domain.products.option;


import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.math.BigDecimal;

@Getter
@RequiredArgsConstructor
public enum Cpu {
  I5("Intel i5", new BigDecimal("0")),
  I7("Intel i7", new BigDecimal("800")),
  I9("Intel i9", new BigDecimal("1500"));

  private final String label;
  private final BigDecimal surcharge;
}
