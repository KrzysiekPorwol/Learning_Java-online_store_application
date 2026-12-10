package shop.service.productService.impl;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.mockito.ArgumentCaptor;
import org.mockito.Captor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import shop.domain.products.Electronic;
import shop.domain.products.Laptop;
import shop.domain.products.Product;
import shop.domain.products.ProductType;
import shop.domain.products.Smartphone;
import shop.dto.CreateProductCommand;
import shop.dto.ProductDto;
import shop.exception.ProductNotFoundException;
import shop.repository.productRepository.ProductRepository;
import shop.service.productService.impl.ProductServiceImpl;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProductServiceImplTest {

  @Mock
  ProductRepository productRepository;

  @Captor
  ArgumentCaptor<Product> productCaptor;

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

  @ParameterizedTest(name = "{0} -> {1}")
  @MethodSource("productTypesWithClasses")
  void shouldCreateProductOfGivenTypeAndSaveIt(ProductType type, Class<? extends Product> expectedClass) {
    CreateProductCommand command = new CreateProductCommand(type, "Product", new BigDecimal("10"), 5);

    productService.add(command);

    verify(productRepository).save(productCaptor.capture());
    Product savedProduct = productCaptor.getValue();
    assertThat(savedProduct).isInstanceOf(expectedClass);
    assertThat(savedProduct.getProductType()).isEqualTo(type);
    assertThat(savedProduct.getName()).isEqualTo("Product");
    assertThat(savedProduct.getBasePrice()).isEqualByComparingTo("10");
    assertThat(savedProduct.getAvailableItems()).isEqualTo(5);
  }

  static Stream<Arguments> productTypesWithClasses() {
    return Stream.of(
        Arguments.of(ProductType.LAPTOP, Laptop.class),
        Arguments.of(ProductType.SMARTPHONE, Smartphone.class),
        Arguments.of(ProductType.ELECTRONIC, Electronic.class)
    );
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

  @Test
  void shouldReturnProductsOfGivenTypeAsDto() {
    Product dell = Laptop.of("Dell", new BigDecimal("3000"), 5);
    when(productRepository.findByType(ProductType.LAPTOP)).thenReturn(List.of(dell));

    List<ProductDto> result = productService.findByType(ProductType.LAPTOP);

    assertThat(result).hasSize(1);
    assertThat(result.getFirst().name()).isEqualTo("Dell");
    assertThat(result.getFirst().type()).isEqualTo(ProductType.LAPTOP);
  }

  @Test
  void shouldReturnEmptyListWhenRepositoryFindsNoProductOfGivenType() {
    when(productRepository.findByType(ProductType.SMARTPHONE)).thenReturn(List.of());

    List<ProductDto> result = productService.findByType(ProductType.SMARTPHONE);

    assertThat(result).isEmpty();
  }

  @Test
  void shouldReturnAllProducts() {
    Product dell = Laptop.of("Dell", new BigDecimal("3000"), 5);
    Product iphone = Smartphone.of("iPhone", new BigDecimal("4000"), 3);
    when(productRepository.findAll()).thenReturn(List.of(dell, iphone));

    List<ProductDto> result = productService.findAll();

    assertThat(result)
        .extracting(ProductDto::name)
        .containsExactly("Dell", "iPhone");
  }

  @Test
  void shouldReturnEmptyListWhenNoProducts() {
    when(productRepository.findAll()).thenReturn(List.of());

    List<ProductDto> result = productService.findAll();

    assertThat(result).isEmpty();
  }

  @Test
  void shouldReturnProductWhenFoundById() {
    Long productId = 1L;
    Product dell = Laptop.of("Dell", new BigDecimal("3000"), 5);
    when(productRepository.findById(productId)).thenReturn(Optional.of(dell));

    ProductDto result = productService.findById(productId);

    assertThat(result.name()).isEqualTo("Dell");
    assertThat(result.type()).isEqualTo(ProductType.LAPTOP);
    assertThat(result.basePrice()).isEqualByComparingTo("3000");
    assertThat(result.availableItems()).isEqualTo(5);
  }

  @Test
  void shouldThrowWhenFindingMissingProductById() {
    Long productId = 1L;
    when(productRepository.findById(productId)).thenReturn(Optional.empty());

    assertThatThrownBy(() -> productService.findById(productId))
        .isInstanceOf(ProductNotFoundException.class);
  }
}