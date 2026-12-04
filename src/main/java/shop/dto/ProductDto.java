package shop.dto;

import shop.domain.ProductType;

import java.math.BigDecimal;

public record ProductDto(
    Long id,
    ProductType productType,
    String name,
    BigDecimal basePrice,
    int availableItems
) {
}
