package shop.service.productService.impl;

import lombok.RequiredArgsConstructor;
import shop.domain.order.OrderLine;
import shop.domain.product.Product;
import shop.exception.OutOfStockException;
import shop.exception.ProductNotFoundException;
import shop.repository.productRepository.ProductRepository;
import shop.service.productService.InventoryService;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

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
    Map<Long, Integer> totalQuantities = lines.stream()
        .collect(Collectors.groupingBy(
            OrderLine::productId,
            Collectors.summingInt(OrderLine::quantity)));

    totalQuantities.forEach((productId, quantity) -> checkAvailability(productId, quantity));
    totalQuantities.forEach((productId, quantity) -> decreaseStock(productId, quantity));
  }

  private void checkAvailability(Long productId, int requestedQuantity) {
    Product product = getProduct(productId);
    int availableItems = product.getAvailableItems();
    if (requestedQuantity > availableItems) {
      throw new OutOfStockException(product.getName(), requestedQuantity, availableItems);
    }
  }

  private void decreaseStock(Long productId, int requestedQuantity) {
    Product product = getProduct(productId);
    int currentStock = product.getAvailableItems();
    int newStock = currentStock - requestedQuantity;
    product.changeAvailableItems(newStock);
    productRepository.save(product);
  }

  private Product getProduct(Long productId) {
    return productRepository
        .findById(productId)
        .orElseThrow(
            () -> new ProductNotFoundException(productId));
  }
}
