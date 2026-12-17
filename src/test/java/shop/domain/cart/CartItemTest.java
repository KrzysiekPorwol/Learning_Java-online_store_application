package shop.domain.cart;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import shop.domain.product.Laptop;
import shop.domain.product.Product;
import shop.domain.product.option.Color;
import shop.domain.product.option.Cpu;
import shop.domain.product.option.Ram;
import shop.domain.product.option.impl.LaptopConfiguration;
import shop.exception.ValidationException;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.assertAll;

class CartItemTest {

  private static final LaptopConfiguration I7_CONFIGURATION = new LaptopConfiguration(Cpu.I7, Ram.GB_16, Color.BLACK);
  private static final LaptopConfiguration I9_CONFIGURATION = new LaptopConfiguration(Cpu.I9, Ram.GB_16, Color.BLACK);

  private final Product laptop = Laptop.of("Dell", new BigDecimal("100"), 5);

  @BeforeEach
  void setUp() {
    laptop.assignId(1L);
  }

  @Test
  void shouldCreateItemWithQuantityOneByDefault() {
    CartItem item = CartItem.of(laptop, I7_CONFIGURATION);

    assertThat(item.quantity()).isEqualTo(1);
  }

  @Test
  void shouldAddSurchargeToUnitPrice() {
    CartItem item = CartItem.of(laptop, I7_CONFIGURATION, 2);

    BigDecimal unitPrice = item.unitPrice();

    assertThat(unitPrice).isEqualByComparingTo("1400");
  }

  @Test
  void shouldMultiplyUnitPriceByQuantity() {
    CartItem item = CartItem.of(laptop, I7_CONFIGURATION, 3);

    BigDecimal lineTotal = item.lineTotal();

    assertThat(lineTotal).isEqualByComparingTo("4200");
  }

  @Test
  void shouldReturnNewItemWhenQuantityChanges() {
    CartItem item = CartItem.of(laptop, I7_CONFIGURATION, 1);

    CartItem changed = item.changeQuantity(4);

    assertAll(
        () -> assertThat(changed.quantity()).isEqualTo(4),
        () -> assertThat(changed.product()).isEqualTo(laptop),
        () -> assertThat(changed.productConfiguration()).isEqualTo(I7_CONFIGURATION)
    );
  }

  @Test
  void shouldBeSamePositionWhenProductAndConfigurationMatch() {
    CartItem item = CartItem.of(laptop, I7_CONFIGURATION, 1);
    CartItem other = CartItem.of(laptop, I7_CONFIGURATION, 5);

    boolean samePosition = item.isSamePosition(other);

    assertThat(samePosition).isTrue();
  }

  @Test
  void shouldNotBeSamePositionWhenConfigurationDiffers() {
    CartItem item = CartItem.of(laptop, I7_CONFIGURATION, 1);
    CartItem other = CartItem.of(laptop, I9_CONFIGURATION, 1);

    boolean samePosition = item.isSamePosition(other);

    assertThat(samePosition).isFalse();
  }

  @Test
  void shouldThrowWhenQuantityIsZero() {
    assertThatThrownBy(() -> CartItem.of(laptop, I7_CONFIGURATION, 0))
        .isInstanceOf(ValidationException.class);
  }

  @Test
  void shouldThrowWhenProductIsNull() {
    assertThatThrownBy(() -> CartItem.of(null, I7_CONFIGURATION, 1))
        .isInstanceOf(IllegalArgumentException.class)
        .hasMessage("product cannot be null");
  }

  @Test
  void shouldThrowWhenConfigurationIsNull() {
    assertThatThrownBy(() -> CartItem.of(laptop, null, 1))
        .isInstanceOf(IllegalArgumentException.class)
        .hasMessage("product configuration cannot be null");
  }
}
