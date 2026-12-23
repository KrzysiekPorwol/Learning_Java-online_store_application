package shop.mapper;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import shop.domain.product.Laptop;
import shop.domain.product.Product;
import shop.domain.product.ProductType;
import shop.dto.ProductDto;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertAll;

class ProductMapperTest {

  private final Product laptop = Laptop.of("Dell", new BigDecimal("100"), 5);

  @BeforeEach
  void setUp() {
    laptop.assignId(1L);
  }

  @Test
  void shouldMapAllFields() {
    ProductDto dto = ProductMapper.toDto(laptop);

    assertAll(
        () -> assertThat(dto.id()).isEqualTo(1L),
        () -> assertThat(dto.type()).isEqualTo(ProductType.LAPTOP),
        () -> assertThat(dto.name()).isEqualTo("Dell"),
        () -> assertThat(dto.basePrice()).isEqualByComparingTo("100"),
        () -> assertThat(dto.availableItems()).isEqualTo(5)
    );
  }
}
