package shop.domain;

import lombok.Getter;
import shop.validation.Validator;

import java.math.BigDecimal;

@Getter
public abstract class Product {

  private final static int MIN_LENGTH_NAME = 3;

  private Long id;
  private final ProductType productType;
  private String name;
  private BigDecimal basePrice;
  private int availableItems;

  protected Product(String name, BigDecimal basePrice, int availableItems, ProductType productType) {
    this.name = validateName(name);
    this.basePrice = Validator.requireGreaterThan(basePrice, BigDecimal.ZERO, "Base Price");
    this.availableItems = Validator.requireAtLeast(availableItems, 0, "Available items");
    this.productType = productType;
  }

  public void assignId(Long id) {
    if (id == null) {
      throw new IllegalArgumentException("id cannot be null");
    }
    if (this.id != null) {
      throw new IllegalStateException("this product already has an ID");
    }
    this.id = id;
  }

  public void changeName(String newName) {
    this.name = validateName(newName);
  }

  public void changeBasePrice(BigDecimal newPrice) {
    this.basePrice = Validator.requireGreaterThan(newPrice, BigDecimal.ZERO, "Base Price");
  }

  public void changeAvailableItems(int value) {
    this.availableItems = Validator.requireAtLeast(value, 0, "Available items");
  }

  private static String validateName(String name) {
    Validator.requireMinLength(name, MIN_LENGTH_NAME, "name");
    return name.strip();
  }
}
