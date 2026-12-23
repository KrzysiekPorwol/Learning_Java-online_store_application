package shop.dto;

import shop.domain.product.ProductType;

import java.math.BigDecimal;

public record CreateProductCommand(
    ProductType type,
    String name,
    BigDecimal basePrice,
    int availableItems
) {
}
