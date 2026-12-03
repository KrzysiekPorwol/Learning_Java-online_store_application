package shop.domain;

import lombok.Getter;

import java.math.BigDecimal;

@Getter
public abstract class Product {

  private Long id;
  private final ProductType productType;
  private String name;
  private BigDecimal basePrice;
  private int availableItems;

  protected Product(String name, BigDecimal basePrice, int availableItems, ProductType productType) {
    if (name == null || name.isBlank()) {
      throw new IllegalArgumentException("name cannot be blank");
    }
    if (basePrice == null || basePrice.signum() <= 0) {
      throw new IllegalArgumentException("basePrice must be greater than 0");
    }
    if (availableItems < 0) {
      throw new IllegalArgumentException("availableItems cannot be negative");
    }
    this.name = name;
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
