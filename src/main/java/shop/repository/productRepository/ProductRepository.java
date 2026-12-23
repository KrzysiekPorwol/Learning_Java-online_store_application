package shop.repository.productRepository;

import shop.domain.product.Product;
import shop.domain.product.ProductType;

import java.util.List;
import java.util.Optional;

public interface ProductRepository {

  void save(Product product);

  void delete(Long id);

  List<Product> findAll();

  List<Product> findByType(ProductType productType);

  Optional<Product> findById(Long id);
}
