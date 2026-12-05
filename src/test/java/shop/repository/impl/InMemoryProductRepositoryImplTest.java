package shop.repository.impl;

import org.junit.jupiter.api.Test;
import shop.domain.Laptop;
import shop.domain.Product;
import shop.exception.ProductNotFoundException;
import shop.repository.ProductRepository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class InMemoryProductRepositoryImplTest {

  private final ProductRepository repository = new InMemoryProductRepositoryImpl();
  private final Product product = Laptop.of("Dell", new BigDecimal("100"), 5);

  @Test
  void shouldPositiveSaveProduct() {
    repository.save(product);

    assertAll(
        () -> assertNotNull(product.getId()),
        () -> assertEquals(Optional.of(product), repository.findById(1L))
    );
  }

  @Test
  void shouldNotFindProductAfterDelete() {
    repository.save(product);

    repository.delete(product.getId());

    assertEquals(Optional.empty(), repository.findById(product.getId()));
  }

  @Test
  void shouldThrowWhenSavingNull() {
    assertThrows(IllegalArgumentException.class,
        () -> repository.save(null));
  }

  @Test
  void shouldAssignNextIdToSecondProduct() {
    Product secondProduct = Laptop.of("MacBook", new BigDecimal("200"), 3);

    repository.save(product);
    repository.save(secondProduct);

    assertAll(
        () -> assertEquals(1L, product.getId()),
        () -> assertEquals(2L, secondProduct.getId())
    );
  }

  @Test
  void shouldThrowWhenDeletingProductThatDoesNotExist() {
    assertThrows(ProductNotFoundException.class,
        () -> repository.delete(99L));
  }

  @Test
  void shouldReturnUnmodifiableListFromFindAll() {
    repository.save(product);

    List<Product> products = repository.findAll();

    assertThrows(UnsupportedOperationException.class,
        () -> products.add(product));
  }
}
