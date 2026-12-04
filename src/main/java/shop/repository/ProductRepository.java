package shop.repository;

import shop.domain.Product;

import java.util.List;
import java.util.Optional;

public interface ProductRepository {

  void addProduct(Product product);

  void removeProduct(Long id);

  List<Product> findAll();

  Optional<Product> findById(Long id);

}
