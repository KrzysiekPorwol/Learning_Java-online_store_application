package shop.mapper;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import shop.domain.product.Electronic;
import shop.domain.product.Laptop;
import shop.domain.product.Product;
import shop.domain.product.Smartphone;
import shop.dto.ProductDto;
import shop.repository.productRepository.json.ProductJson;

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

  public static ProductJson toJson(Product product) {
    return new ProductJson(
        product.getId(),
        product.getProductType(),
        product.getName(),
        product.getBasePrice(),
        product.getAvailableItems());
  }

  public static Product fromJson(ProductJson productJson) {
    Product product = switch (productJson.productType()) {
      case ELECTRONIC -> Electronic.of(productJson.name(), productJson.basePrice(), productJson.availableItems());
      case LAPTOP -> Laptop.of(productJson.name(), productJson.basePrice(), productJson.availableItems());
      case SMARTPHONE -> Smartphone.of(productJson.name(), productJson.basePrice(), productJson.availableItems());
    };
    product.assignId(productJson.id());
    return product;
  }
}
