package shop.repository.productRepository.impl;

import org.junit.jupiter.api.Test;
import shop.domain.products.Laptop;
import shop.domain.products.Product;
import shop.domain.products.ProductType;
import shop.domain.products.Smartphone;
import shop.exception.ProductNotFoundException;
import shop.repository.productRepository.ProductRepository;
import shop.repository.productRepository.impl.InMemoryProductRepositoryImpl;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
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

  @Test
  void shouldReturnOnlyProductsOfGivenType() {
    Product dell = Laptop.of("Dell", new BigDecimal("3000"), 5);
    Product iphone = Smartphone.of("iPhone", new BigDecimal("4000"), 3);
    Product lenovo = Laptop.of("Lenovo", new BigDecimal("2500"), 2);
    repository.save(dell);
    repository.save(iphone);
    repository.save(lenovo);

    List<Product> result = repository.findByType(ProductType.LAPTOP);

    assertThat(result)
        .extracting(Product::getName)
        .containsExactlyInAnyOrder("Dell", "Lenovo");
  }

  @Test
  void shouldReturnEmptyListWhenNoProductOfGivenType() {
    Product dell = Laptop.of("Dell", new BigDecimal("3000"), 5);
    repository.save(dell);

    List<Product> result = repository.findByType(ProductType.SMARTPHONE);

    assertThat(result).isEmpty();
  }
}
