package shop.dto;

import shop.domain.products.ProductType;

import java.math.BigDecimal;

public record CreateProductCommand(
    ProductType type,
    String name,
    BigDecimal basePrice,
    int availableItems
) {
}
