package shop.dto;

import shop.domain.products.ProductType;

import java.math.BigDecimal;

public record ProductDto(
    Long id,
    ProductType type,
    String name,
    BigDecimal basePrice,
    int availableItems
) {

  @Override
  public String toString() {
    return String.format("#%-4d %-12s %-30s %10.2f zł   dostępnych: %d szt.",
        id, type, name, basePrice, availableItems);
  }
}
