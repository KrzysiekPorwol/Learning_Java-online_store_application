package shop.domain.products;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.util.Optional;

@RequiredArgsConstructor
@Getter
public enum ProductType {
  LAPTOP(1, "Laptop"), SMARTPHONE(2, "Smartphone"), ELECTRONIC(3, "Electronic");

  private final int number;
  private final String description;

  public static Optional<ProductType> fromNumber(int number) {
    for (ProductType m : values()) {
      if (number == m.getNumber()) {
        return Optional.of(m);
      }
    }
    return Optional.empty();
  }
}
