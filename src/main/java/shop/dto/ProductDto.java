package shop.dto;

import shop.domain.product.ProductType;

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
    return String.format("#%-4d %-12s %-30s %10.2f PLN   available: %d pcs",
        id, type, name, basePrice, availableItems);
  }
}
