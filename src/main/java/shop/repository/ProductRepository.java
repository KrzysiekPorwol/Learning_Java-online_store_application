package shop.repository;

import shop.domain.Product;

import java.util.List;
import java.util.Optional;

public interface ProductRepository {

  void save(Product product);

  void delete(Long id);

  List<Product> findAll();

  Optional<Product> findById(Long id);

}
