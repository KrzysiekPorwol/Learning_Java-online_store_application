package shop.service.productService.impl;

import lombok.RequiredArgsConstructor;
import shop.domain.products.*;
import shop.dto.CreateProductCommand;
import shop.dto.ProductDto;
import shop.exception.ProductNotFoundException;
import shop.mapper.ProductMapper;
import shop.repository.productRepository.ProductRepository;
import shop.service.productService.ProductService;

import java.math.BigDecimal;
import java.util.List;

@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

  private final ProductRepository productRepository;

  @Override
  public void add(CreateProductCommand command) {
    Product newProduct = switch (command.type()) {
      case LAPTOP -> Laptop.of(command.name(), command.basePrice(), command.availableItems());
      case SMARTPHONE -> Smartphone.of(command.name(), command.basePrice(), command.availableItems());
      case ELECTRONIC -> Electronic.of(command.name(), command.basePrice(), command.availableItems());
    };
    productRepository.save(newProduct);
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
    return productRepository.findByType(productType).stream()
        .map(ProductMapper::toDto).toList();
  }

  private Product getProduct(Long id) {
    return productRepository.findById(id).orElseThrow(
        () -> new ProductNotFoundException(id)
    );
  }
}
