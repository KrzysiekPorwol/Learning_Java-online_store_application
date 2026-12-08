package shop.service.impl;

import lombok.RequiredArgsConstructor;
import shop.domain.Product;
import shop.exception.ProductNotFoundException;
import shop.repository.ProductRepository;
import shop.service.InventoryService;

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

