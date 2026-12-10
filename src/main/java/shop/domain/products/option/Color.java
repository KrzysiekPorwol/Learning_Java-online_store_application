package shop.domain.products.option;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.math.BigDecimal;

@Getter
@RequiredArgsConstructor
public enum Color {

  BLUE("blue", new BigDecimal("0")),
  BLACK("black", new BigDecimal("0")),
  WHITE("white", new BigDecimal("0"));

  private final String label;
  private final BigDecimal surcharge;
}
