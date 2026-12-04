package shop.service;

import shop.domain.Product;
import shop.domain.ProductType;
import shop.dto.ProductDto;

import java.math.BigDecimal;
import java.util.List;

public interface ProductService {

  void add(Product product);

  void remove(Long id);

  void editName(Long id, String newName);

  void editBasePrice(Long id, BigDecimal newBasePrice);

  List<ProductDto> findAll();

  ProductDto findById(Long id);

  List<ProductDto> findByType(ProductType productType);

}
