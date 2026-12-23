package shop.service.productService.impl;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import shop.domain.order.OrderLine;
import shop.domain.product.Laptop;
import shop.domain.product.Product;
import shop.exception.OutOfStockException;
import shop.exception.ProductNotFoundException;
import shop.exception.ValidationException;
import shop.repository.productRepository.ProductRepository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class InventoryServiceImplTest {

  @Mock
  ProductRepository productRepository;

  InventoryServiceImpl invService;

  @BeforeEach
  void setUp() {
    invService = new InventoryServiceImpl(productRepository);
  }

  @Test
  void shouldChangeAvailableItemsInProduct() {
    Product product = Laptop.of("Dell", new BigDecimal("100"), 5);
    when(productRepository.findById(1L)).thenReturn(Optional.of(product));

    invService.setStock(1L, 10);

    verify(productRepository).save(product);
    assertThat(product.getAvailableItems()).isEqualTo(10);
  }

  @Test
  void shouldThrowWhenSettingStockOfMissingProduct() {
    Long productId = 1L;
    when(productRepository.findById(productId)).thenReturn(Optional.empty());

    assertThatThrownBy(() -> invService.setStock(productId, 10))
        .isInstanceOf(ProductNotFoundException.class);

    verify(productRepository, never()).save(any());
  }

  @Test
  void shouldThrowAndNotSaveWhenStockIsNegative() {
    Long productId = 1L;
    Product product = Laptop.of("Dell", new BigDecimal("100"), 5);
    when(productRepository.findById(productId)).thenReturn(Optional.of(product));

    assertThatThrownBy(() -> invService.setStock(productId, -1))
        .isInstanceOf(ValidationException.class);

    verify(productRepository, never()).save(any());
    assertThat(product.getAvailableItems()).isEqualTo(5);
  }

  @Test
  void shouldDecreaseStockByTotalQuantityOfSameProduct() {
    Product product = Laptop.of("Dell", new BigDecimal("100"), 10);
    when(productRepository.findById(1L)).thenReturn(Optional.of(product));

    invService.reserve(List.of(lineOf("CPU - i5"), lineOf("CPU - i7")));

    assertThat(product.getAvailableItems()).isEqualTo(4);
    verify(productRepository).save(product);
  }

  @Test
  void shouldThrowAndKeepStockWhenLinesOfSameProductExceedStockTogether() {
    Product product = Laptop.of("Dell", new BigDecimal("100"), 5);
    when(productRepository.findById(1L)).thenReturn(Optional.of(product));
    List<OrderLine> lines = List.of(lineOf("CPU - i5"), lineOf("CPU - i7"));

    assertThatThrownBy(() -> invService.reserve(lines))
        .isInstanceOf(OutOfStockException.class);
    assertThat(product.getAvailableItems()).isEqualTo(5);
    verify(productRepository, never()).save(any());
  }

  private static OrderLine lineOf(String configuration) {
    return new OrderLine(1L, "Dell", configuration, new BigDecimal("100"), 3);
  }
}
