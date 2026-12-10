package shop.repository.productRepository.impl;

import shop.domain.products.Product;
import shop.domain.products.ProductType;
import shop.exception.ProductNotFoundException;
import shop.repository.productRepository.ProductRepository;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

public class InMemoryProductRepositoryImpl implements ProductRepository {

  private final Map<Long, Product> products = new HashMap<>();
  private final AtomicLong nextId = new AtomicLong(1);

  @Override
  public void save(Product product) {
    if (product == null) {
      throw new IllegalArgumentException("product cannot be null");
    }
    if (product.getId() == null) {
      product.assignId(nextId.getAndIncrement());
    }
    products.put(product.getId(), product);
  }

  @Override
  public void delete(Long id) {
    if (products.get(id) != null) {
      products.remove(id);
    } else {
      throw new ProductNotFoundException(id);
    }
  }

  @Override
  public List<Product> findAll() {
    return List.copyOf(products.values());
  }

  @Override
  public List<Product> findByType(ProductType productType) {
    return products.values()
        .stream()
        .filter(
            product -> product.getProductType()==(productType))
        .toList();
  }

  @Override
  public Optional<Product> findById(Long id) {
    return Optional.ofNullable(products.get(id));
  }
}
