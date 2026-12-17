package shop.domain.product;

import org.junit.jupiter.api.Test;
import shop.exception.ValidationException;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class ProductTest {
  @Test
  void shouldCreateProductWhenDataIsValid() {
    Product product = Laptop.of("  Dell XPS  ", new BigDecimal("3999"), 0);

    assertAll(
        () -> assertEquals("Dell XPS", product.getName()),
        () -> assertEquals(new BigDecimal("3999"), product.getBasePrice()),
        () -> assertEquals(0, product.getAvailableItems()),
        () -> assertEquals(ProductType.LAPTOP, product.getProductType()),
        () -> assertNull(product.getId())
    );
  }

  @Test
  void shouldThrowWhenNameIsNull() {
    assertThatThrownBy(() -> Laptop.of(null, new BigDecimal("10"), 1))
        .isInstanceOf(IllegalArgumentException.class);
  }

  @Test
  void shouldThrowWhenBasePriceIsNull() {
    assertThatThrownBy(() -> Laptop.of("Laptop", null, 1))
        .isInstanceOf(IllegalArgumentException.class);
  }

  @ParameterizedTest(name = "blank name: ''{0}'' - is rejected")
  @ValueSource(strings = {"    ", ""})
  void shouldThrowWhenNameIsBlank(String invalidName) {
    assertThatThrownBy(() -> Laptop.of(invalidName, new BigDecimal("10"), 1))
        .isInstanceOf(ValidationException.class);
  }

  @ParameterizedTest(name = "Available Items: ''{0}'' - is Negative Number")
  @ValueSource(ints = {-1, -1241251252,})
  void shouldThrowWhenAvailableItemsIsNegativeNumber(int invalidNumber) {
    assertThatThrownBy(() -> Laptop.of("Laptop", new BigDecimal("10"), invalidNumber))
        .isInstanceOf(ValidationException.class);
  }

  @ParameterizedTest(name = "base price: {0} - is rejected")
  @ValueSource(strings = {"0", "-0.01", "-100"})
  void shouldThrowWhenBasePriceIsNotPositive(String invalidPrice) {
    assertThatThrownBy(() -> Laptop.of("Laptop", new BigDecimal(invalidPrice), 1))
        .isInstanceOf(ValidationException.class);
  }

  @ParameterizedTest(name = "base price: {0} - is rejected")
  @ValueSource(strings = {"0", "-0.01", "-100"})
  void shouldThrowWhenNewBasePriceIsNotPositive(String invalidPrice) {
    Product laptop = Laptop.of("Good name", new BigDecimal("100"), 1);

    assertThatThrownBy(() -> laptop.changeBasePrice(new BigDecimal(invalidPrice)))
        .isInstanceOf(ValidationException.class);
  }

  @ParameterizedTest(name = "Available Items: ''{0}'' - is Negative Number")
  @ValueSource(ints = {-1, -1241251252,})
  void shouldThrowWhenNewAvailableItemsIsNegativeNumber(int invalidNumber) {
    Product laptop = Laptop.of("Good name", new BigDecimal("100"), 1);

    assertThatThrownBy(() -> laptop.changeAvailableItems(invalidNumber))
        .isInstanceOf(ValidationException.class);
  }


  @ParameterizedTest(name = "name: ''{0}'' - is too short")
  @ValueSource(strings = {"TV", "  TV  "})
  void shouldThrowWhenNameIsTooShort(String shortName) {
    assertThatThrownBy(() -> Laptop.of(shortName, new BigDecimal("10"), 1))
        .isInstanceOf(ValidationException.class);
  }

  @ParameterizedTest(name = "name: ''{0}'' - is too short")
  @ValueSource(strings = {"TV", "  TV  "})
  void shouldThrowWhenNewNameIsTooShort(String shortName) {
    Product laptop = Laptop.of("Good name", new BigDecimal("10"), 1);

    assertThatThrownBy(() -> laptop.changeName(shortName))
        .isInstanceOf(ValidationException.class);
  }

  @Test
  void shouldAcceptNameWithMinimumLength() {
    Product product = Laptop.of("Mac", new BigDecimal("10"), 1);

    assertEquals("Mac", product.getName());
  }

  @Test
  void shouldChangeNameWhenNewNameIsValid() {
    Product laptop = Laptop.of("Good name", new BigDecimal("100"), 1);

    laptop.changeName("  Dell XPS  ");

    assertEquals("Dell XPS", laptop.getName());
  }

  @Test
  void shouldChangeBasePriceWhenNewPriceIsPositive() {
    Product laptop = Laptop.of("Good name", new BigDecimal("100"), 1);

    laptop.changeBasePrice(new BigDecimal("0.01"));

    assertEquals(new BigDecimal("0.01"), laptop.getBasePrice());
  }

  @Test
  void shouldChangeAvailableItemsToZero() {
    Product laptop = Laptop.of("Good name", new BigDecimal("100"), 1);

    laptop.changeAvailableItems(0);

    assertEquals(0, laptop.getAvailableItems());
  }
}
