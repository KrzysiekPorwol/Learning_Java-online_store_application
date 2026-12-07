package shop.service.impl;

import lombok.RequiredArgsConstructor;
import shop.domain.Product;
import shop.domain.ProductType;
import shop.dto.ProductDto;
import shop.exception.ProductNotFoundException;
import shop.mapper.ProductMapper;
import shop.repository.ProductRepository;
import shop.service.ProductService;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

  private final ProductRepository productRepository;

  @Override
  public void add(Product product) {
    productRepository.save(product);
  }

  @Override
  public void remove(Long id) {
    getProduct(id);
    productRepository.delete(id);
  }

  @Override
  public void editName(Long id, String newName) {
    Product product = getProduct(id);
    product.changeName(newName);
    productRepository.save(product);
  }

  @Override
  public void editBasePrice(Long id, BigDecimal newBasePrice) {
    Product product = getProduct(id);
    product.changeBasePrice(newBasePrice);
    productRepository.save(product);
  }

  @Override
  public List<ProductDto> findAll() {
    return productRepository.findAll()
        .stream()
        .map(ProductMapper::toDto).toList();
  }

  @Override
  public ProductDto findById(Long id) {
    Product product = getProduct(id);
    return ProductMapper.toDto(product);
  }

  @Override
  public List<ProductDto> findByType(ProductType productType) {
    return productRepository.findAll()
        .stream()
        .filter(product -> product.getProductType()==(productType))
        .map(ProductMapper::toDto).toList();

  }

  private Product getProduct(Long id) {
    return productRepository.findById(id).orElseThrow(
        () -> new ProductNotFoundException(id)
    );
  }
}
