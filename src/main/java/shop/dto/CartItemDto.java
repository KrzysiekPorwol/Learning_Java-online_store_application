package shop.dto;

import java.math.BigDecimal;

public record CartItemDto(
    Long productId,
    String name,
    String configuration,
    int quantity,
    BigDecimal lineTotal
) {

  @Override
  public String toString() {
    return String.format("#%-4d %-30s x%-3d %10.2f PLN   %s",
        productId, name, quantity, lineTotal, configuration);
  }
}
