package shop.domain.products;


import java.math.BigDecimal;

public class Laptop extends Product {

  private Laptop(String name, BigDecimal basePrice, int availableItems) {
    super(name, basePrice, availableItems, ProductType.LAPTOP);
  }

  public static Laptop of(String name, BigDecimal basePrice, int availableItems) {
    return new Laptop(name, basePrice, availableItems);
  }
}
