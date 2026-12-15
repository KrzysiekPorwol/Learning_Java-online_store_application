package shop.mapper;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import shop.domain.product.Product;
import shop.dto.ProductDto;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public final class ProductMapper {

  public static ProductDto toDto(Product product) {
    return new ProductDto(
        product.getId(),
        product.getProductType(),
        product.getName(),
        product.getBasePrice(),
        product.getAvailableItems());
  }

}
