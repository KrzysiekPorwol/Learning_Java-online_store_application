package shop.domain.order;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import shop.domain.cart.CartItem;
import shop.domain.product.Laptop;
import shop.domain.product.Product;
import shop.domain.product.option.Color;
import shop.domain.product.option.Cpu;
import shop.domain.product.option.Ram;
import shop.domain.product.option.impl.LaptopConfiguration;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertAll;

class OrderLineTest {

  private static final LaptopConfiguration CONFIGURATION = new LaptopConfiguration(Cpu.I7, Ram.GB_32, Color.BLACK);

  private final Product laptop = Laptop.of("Dell", new BigDecimal("100"), 5);

  @BeforeEach
  void setUp() {
    laptop.assignId(1L);
  }

  @Test
  void shouldCopyDataFromCartItem() {
    CartItem cartItem = CartItem.of(laptop, CONFIGURATION, 2);

    OrderLine line = OrderLine.from(cartItem);

    assertAll(
        () -> assertThat(line.productId()).isEqualTo(1L),
        () -> assertThat(line.productName()).isEqualTo("Dell"),
        () -> assertThat(line.configurationDescription()).isEqualTo(CONFIGURATION.description()),
        () -> assertThat(line.unitPrice()).isEqualByComparingTo("2400"),
        () -> assertThat(line.quantity()).isEqualTo(2)
    );
  }

  @Test
  void shouldKeepPriceAndNameWhenProductChangesLater() {
    CartItem cartItem = CartItem.of(laptop, CONFIGURATION, 1);
    OrderLine line = OrderLine.from(cartItem);

    laptop.changeBasePrice(new BigDecimal("999"));
    laptop.changeName("Lenovo");

    assertAll(
        () -> assertThat(line.unitPrice()).isEqualByComparingTo("2400"),
        () -> assertThat(line.productName()).isEqualTo("Dell"),
        // koszyk dalej wskazuje na produkt, więc ma nową cenę
        () -> assertThat(cartItem.unitPrice()).isEqualByComparingTo("3299")
    );
  }
}
