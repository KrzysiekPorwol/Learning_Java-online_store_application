package shop.cli.options;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.util.Optional;

@RequiredArgsConstructor
@Getter
public enum AdminMenuOption {
  ADD_PRODUCT(1, "Add product"),
  EDIT_PRODUCT(2, "Edit product"),
  REMOVE_PRODUCT(3, "Remove product"),
  PROCESS_ORDERS(4, "Process orders"),
  BACK(0, "Go back");

  private final int number;
  private final String description;

  public static Optional<AdminMenuOption> fromNumber(int number) {
    for (AdminMenuOption m : values()) {
      if (number == m.getNumber()) {
        return Optional.of(m);
      }
    }
    return Optional.empty();
  }
}
