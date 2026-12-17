package shop.domain.cart;

import shop.domain.product.Product;
import shop.domain.product.option.ProductConfiguration;
import shop.validation.Validator;

import java.math.BigDecimal;

public record CartItem(Product product, ProductConfiguration productConfiguration, int quantity) {

  public CartItem {
    Validator.requireNonNull(product, "product");
    Validator.requireNonNull(productConfiguration, "product configuration");
    Validator.requireAtLeast(quantity, 1, "quantity");
  }

  public static CartItem of(Product product, ProductConfiguration productConfiguration, int quantity) {
    return new CartItem(product, productConfiguration, quantity);
  }

  public static CartItem of(Product product, ProductConfiguration productConfiguration) {
    return new CartItem(product, productConfiguration, 1);
  }

  public CartItem changeQuantity (int newQuantity) {
    return of(product, productConfiguration, newQuantity);
  }

  public boolean isSamePosition(CartItem other) {
    return product().getId().equals(other.product().getId()) && productConfiguration().equals(other.productConfiguration());
  }

  public BigDecimal unitPrice() {
    return product.getBasePrice().add(productConfiguration.surcharge());
  }

  public BigDecimal lineTotal() {
    return unitPrice().multiply(BigDecimal.valueOf(quantity));
  }

}
