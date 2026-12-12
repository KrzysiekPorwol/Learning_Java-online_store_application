package shop.service.productService.impl;

import lombok.RequiredArgsConstructor;
import shop.domain.products.Product;
import shop.exception.ProductNotFoundException;
import shop.repository.productRepository.ProductRepository;
import shop.service.productService.InventoryService;

@RequiredArgsConstructor
public class InventoryServiceImpl implements InventoryService {

  private final ProductRepository productRepository;

  @Override
  public synchronized void setStock(Long productId, int stock) {
    Product product = productRepository
        .findById(productId)
        .orElseThrow(
        () -> new ProductNotFoundException(productId));
    product.changeAvailableItems(stock);
    productRepository.save(product);
  }
}

