package shop.domain.products.option;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.math.BigDecimal;

@Getter
@RequiredArgsConstructor
public enum Accessory {
  HEADPHONES("Headphone Sony", new BigDecimal("150")),
  CASE("Case", new BigDecimal("49")),
  CHARGER("Charger", new BigDecimal("99")),
  PROTECTIVE_GLASS("Protective glass", new BigDecimal("49"));


  private final String label;
  private final BigDecimal surcharge;
}
