package shop.domain.products;

import java.math.BigDecimal;

public class Electronic extends Product {

  private Electronic(String name, BigDecimal basePrice, int availableItems) {
    super(name, basePrice, availableItems, ProductType.ELECTRONIC);
  }

  public static Electronic of(String name, BigDecimal basePrice, int availableItems) {
    return new Electronic(name, basePrice, availableItems);
  }
}
