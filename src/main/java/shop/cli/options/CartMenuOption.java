package shop.cli.options;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.util.Optional;

@RequiredArgsConstructor
@Getter
public enum CartMenuOption {
  ADD_PRODUCT(1, "Add product"),
  REMOVE_PRODUCT(2, "Remove product"),
  BACK(0, "Go back");

  private final int number;
  private final String description;

  public static Optional<CartMenuOption> fromNumber(int number) {
    for (CartMenuOption m : values()) {
      if (number == m.getNumber()) {
        return Optional.of(m);
      }
    }
    return Optional.empty();
  }
}
