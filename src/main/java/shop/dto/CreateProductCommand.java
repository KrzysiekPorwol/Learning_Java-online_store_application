package shop.dto;

import shop.domain.ProductType;

import java.math.BigDecimal;

public record CreateProductCommand(
    ProductType productType,
    String name,
    BigDecimal basePrice,
    int availableItems
) {
}
