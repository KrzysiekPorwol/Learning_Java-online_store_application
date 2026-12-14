package shop.dto;

import shop.domain.product.option.ProductConfiguration;

public record AddToCartCommand(
    Long productId,
    int quantity,
    ProductConfiguration configuration
) {
}
