package shop.domain.products.option;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.math.BigDecimal;
@Getter
@RequiredArgsConstructor
public enum BatteryCapacity {
  NORMAL("4000mAh", new BigDecimal("0")),
  BIG("5000mAh", new BigDecimal("500"));

  private final String label;
  private final BigDecimal surcharge;
}
