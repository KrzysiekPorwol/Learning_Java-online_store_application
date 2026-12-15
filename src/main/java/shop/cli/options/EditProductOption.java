package shop.cli.options;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.util.Optional;

@RequiredArgsConstructor
@Getter
public enum EditProductOption {
  EDIT_NAME(1, "Edit name"),
  EDIT_BASE_PRICE(2, "Edit base price"),
  EDIT_STOCK(3, "Edit available items"),
  BACK(0, "Go back");

  private final int number;
  private final String description;

  public static Optional<EditProductOption> fromNumber(int number) {
    for (EditProductOption m : values()) {
      if (number == m.getNumber()) {
        return Optional.of(m);
      }
    }
    return Optional.empty();
  }
}
