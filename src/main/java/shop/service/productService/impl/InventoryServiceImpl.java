package shop.service.productService.impl;

import lombok.RequiredArgsConstructor;
import shop.domain.cart.CartItem;
import shop.domain.order.OrderLine;
import shop.domain.product.Product;
import shop.exception.OutOfStockException;
import shop.exception.ProductNotFoundException;
import shop.repository.productRepository.ProductRepository;
import shop.service.productService.InventoryService;

import java.util.List;

@RequiredArgsConstructor
public class InventoryServiceImpl implements InventoryService {

  private final ProductRepository productRepository;

  @Override
  public synchronized void setStock(Long productId, int stock) {
    Product product = getProduct(productId);
    product.changeAvailableItems(stock);
    productRepository.save(product);
  }

  @Override
  public synchronized void reserve(List<OrderLine> lines) {
    lines.forEach(this::checkAvailability);
    lines.forEach(this::decreaseStock);
  }

  private void checkAvailability(OrderLine line) {
    Product product = getProduct(line.productId());
    if (line.quantity() > product.getAvailableItems()) {
      throw new OutOfStockException(product.getName(), line.quantity(), product.getAvailableItems());
    }
  }

  private void decreaseStock(OrderLine line) {
    Product product = getProduct(line.productId());
    product.changeAvailableItems(product.getAvailableItems() - line.quantity());
    productRepository.save(product);
  }

  private Product getProduct(Long productId) {
    return productRepository
        .findById(productId)
        .orElseThrow(
            () -> new ProductNotFoundException(productId));
  }
}

