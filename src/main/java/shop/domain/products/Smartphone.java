package shop.domain.products;

import java.math.BigDecimal;

public class Smartphone extends Product {
  private Smartphone(String name, BigDecimal basePrice, int availableItems) {
    super(name, basePrice, availableItems, ProductType.SMARTPHONE);
  }

  public static Smartphone of(String name, BigDecimal basePrice, int availableItems) {
    return new Smartphone(name, basePrice, availableItems);
  }
}

