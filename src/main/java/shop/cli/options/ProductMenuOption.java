package shop.cli.options;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.util.Optional;

@RequiredArgsConstructor
@Getter
public enum ProductMenuOption {
  SHOW_ALL_PRODUCTS(1, "Show all products"),
  SHOW_CHOSEN_TYPE_PRODUCTS(2, "Show a specific product type"),
  SHOW_PRODUCT_WITH_SPECIFIC_ID(3, "Show product with specific id"),
  BACK(0, "Go back");

  private final int number;
  private final String description;

  public static Optional<ProductMenuOption> fromNumber(int number) {
    for (ProductMenuOption m : values()) {
      if (number == m.getNumber()) {
        return Optional.of(m);
      }
    }
    return Optional.empty();
  }
}
