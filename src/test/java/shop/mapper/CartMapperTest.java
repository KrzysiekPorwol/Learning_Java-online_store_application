package shop.mapper;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import shop.domain.cart.Cart;
import shop.domain.cart.CartItem;
import shop.domain.product.Laptop;
import shop.domain.product.Product;
import shop.domain.product.Smartphone;
import shop.domain.product.option.BatteryCapacity;
import shop.domain.product.option.Color;
import shop.domain.product.option.Cpu;
import shop.domain.product.option.Ram;
import shop.domain.product.option.impl.LaptopConfiguration;
import shop.domain.product.option.impl.SmartphoneConfiguration;
import shop.dto.CartDto;
import shop.dto.CartItemDto;

import java.math.BigDecimal;
import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertAll;

class CartMapperTest {

  private static final LaptopConfiguration I7_CONFIGURATION = new LaptopConfiguration(Cpu.I7, Ram.GB_16, Color.BLACK);

  private final Product laptop = Laptop.of("Dell", new BigDecimal("100"), 5);
  private final Cart cart = new Cart();

  @BeforeEach
  void setUp() {
    laptop.assignId(1L);
  }

  @Test
  void shouldMapItemWithLineTotalAndConfigurationDescription() {
    cart.addProduct(CartItem.of(laptop, I7_CONFIGURATION, 2));

    CartDto dto = CartMapper.toDto(cart, BigDecimal.ZERO);

    assertThat(dto.items()).hasSize(1);
    CartItemDto item = dto.items().getFirst();
    assertAll(
        () -> assertThat(item.productId()).isEqualTo(1L),
        () -> assertThat(item.name()).isEqualTo("Dell"),
        () -> assertThat(item.configuration()).isEqualTo(I7_CONFIGURATION.description()),
        () -> assertThat(item.quantity()).isEqualTo(2),
        () -> assertThat(item.lineTotal()).isEqualByComparingTo("2800")
    );
  }

  @Test
  void shouldMapSubtotalDiscountAndTotal() {
    Product phone = Smartphone.of("Samsung", new BigDecimal("2000"), 5);
    phone.assignId(2L);
    cart.addProduct(CartItem.of(laptop, I7_CONFIGURATION, 2));
    cart.addProduct(CartItem.of(phone, new SmartphoneConfiguration(Color.BLACK, BatteryCapacity.NORMAL, Set.of()), 1));

    CartDto dto = CartMapper.toDto(cart, new BigDecimal("480"));

    assertAll(
        () -> assertThat(dto.items()).hasSize(2),
        () -> assertThat(dto.subtotal()).isEqualByComparingTo("4800"),
        () -> assertThat(dto.discount()).isEqualByComparingTo("480"),
        () -> assertThat(dto.total()).isEqualByComparingTo("4320")
    );
  }
}
