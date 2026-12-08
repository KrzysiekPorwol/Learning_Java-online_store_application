package shop.service.impl;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import shop.domain.Laptop;
import shop.domain.Product;
import shop.exception.ProductNotFoundException;
import shop.exception.ValidationException;
import shop.repository.ProductRepository;
import shop.service.ProductService;

import java.math.BigDecimal;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.junit.jupiter.api.Assertions.*;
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
}

