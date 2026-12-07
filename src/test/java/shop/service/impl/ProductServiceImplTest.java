package shop.service.impl;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import shop.domain.Laptop;
import shop.domain.Product;
import shop.exception.ProductNotFoundException;
import shop.repository.ProductRepository;

import java.math.BigDecimal;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProductServiceImplTest {

  @Mock
  ProductRepository productRepository;

  @InjectMocks
  ProductServiceImpl productService;

  @Test
  void shouldChangeBasePriceAndSaveProduct() {
    Long productId = 1L;
    BigDecimal newBasePrice = new BigDecimal("149.99");
    Product product = Laptop.of("Laptop", new BigDecimal("10"), 5);
    when(productRepository.findById(productId)).thenReturn(Optional.of(product));

    productService.editBasePrice(productId, newBasePrice);

    verify(productRepository).save(product);
    assertThat(product.getBasePrice()).isEqualByComparingTo(newBasePrice);
  }

  @Test
  void shouldThrowWhenEditingBasePriceOfMissingProduct() {
    Long productId = 1L;
    BigDecimal newBasePrice = new BigDecimal("149.99");

    when(productRepository.findById(productId)).thenReturn(Optional.empty());

    assertThatThrownBy(() -> productService.editBasePrice(productId, newBasePrice))
        .isInstanceOf(ProductNotFoundException.class);
    verify(productRepository, never()).save(any());
  }

  @Test
  void shouldChangeNameAndSaveProduct() {
    Long productId = 1L;
    String newName = "NewLaptop";
    Product product = Laptop.of("Laptop", new BigDecimal("10"), 5);
    when(productRepository.findById(productId)).thenReturn(Optional.of(product));

    productService.editName(productId, newName);

    verify(productRepository).save(product);
    assertThat(product.getName()).isEqualTo(newName);
  }

  @Test
  void shouldThrowWhenEditingNameOfMissingProduct() {
    Long productId = 1L;
    String newName = "newLaptop";

    when(productRepository.findById(productId)).thenReturn(Optional.empty());

    assertThatThrownBy(() -> productService.editName(productId, newName))
        .isInstanceOf(ProductNotFoundException.class);
    verify(productRepository, never()).save(any());
  }

  @Test
  void shouldAddAndSaveProduct() {
    Product product = Laptop.of("Laptop", new BigDecimal("10"), 5);

    productService.add(product);

    verify(productRepository).save(product);
  }

  @Test
  void shouldRemoveProduct() {
    Long productId = 1L;
    Product product = Laptop.of("Laptop", new BigDecimal("10"), 5);
    when(productRepository.findById(productId)).thenReturn(Optional.of(product));

    productService.remove(productId);

    verify(productRepository).delete(productId);
  }

  @Test
  void shouldThrowWhenRemovingMissingProduct() {
    Long productId = 1L;
    when(productRepository.findById(productId)).thenReturn(Optional.empty());

    assertThatThrownBy(() -> productService.remove(productId))
        .isInstanceOf(ProductNotFoundException.class);
    verify(productRepository, never()).delete(any());
  }
}