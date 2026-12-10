package shop.service.productService;

import shop.domain.products.ProductType;
import shop.dto.CreateProductCommand;
import shop.dto.ProductDto;

import java.math.BigDecimal;
import java.util.List;

public interface ProductService {

  void add(CreateProductCommand command);

  void remove(Long id);

  void editName(Long id, String newName);

  void editBasePrice(Long id, BigDecimal newBasePrice);

  List<ProductDto> findAll();

  ProductDto findById(Long id);

  List<ProductDto> findByType(ProductType productType);

}
