package shop.repository.productRepository.json;

import shop.domain.product.ProductType;

import java.math.BigDecimal;

public record ProductJson(
    Long id,
    ProductType productType,
    String name,
    BigDecimal basePrice,
    int availableItems
) {
}
