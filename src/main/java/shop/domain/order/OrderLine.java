package shop.domain.order;

import shop.domain.cart.CartItem;
import shop.validation.Validator;

import java.math.BigDecimal;

public record OrderLine(
    Long productId,
    String productName,
    String configurationDescription,
    BigDecimal unitPrice,
    int quantity) {

  public OrderLine {
    Validator.requireNonNull(productId, "product ID");
    Validator.requireNonNull(productName, "product name");
    Validator.requireNonNull(configurationDescription, "product configuration");
    Validator.requireAtLeast(quantity, 1, "quantity");
    Validator.requireGreaterThan(unitPrice, BigDecimal.ZERO, "unitPrice");
  }

  public static OrderLine from(CartItem cartItem) {
    return new OrderLine(
        cartItem.product().getId(),
        cartItem.product().getName(),
        cartItem.productConfiguration().description(),
        cartItem.unitPrice(),
        cartItem.quantity()
        );
  }

  public BigDecimal lineTotal() {
    return unitPrice.multiply(BigDecimal.valueOf(quantity));
  }
}
