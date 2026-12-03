package shop.domain;

import lombok.Getter;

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
    if (name == null) {
      throw new IllegalArgumentException("name cannot be null");
    }
    if (name.strip().length() < MIN_LENGTH_NAME) {
      throw new IllegalArgumentException("name cannot be shorter than " + MIN_LENGTH_NAME);
    }
    if (basePrice == null || basePrice.signum() <= 0) {
      throw new IllegalArgumentException("basePrice must be greater than 0");
    }
    if (availableItems < 0) {
      throw new IllegalArgumentException("availableItems cannot be negative");
    }
    this.name = name.strip();
    this.basePrice = basePrice;
    this.availableItems = availableItems;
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

}
