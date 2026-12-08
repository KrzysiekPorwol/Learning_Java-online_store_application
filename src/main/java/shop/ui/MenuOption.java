package shop.ui;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.util.Optional;

@RequiredArgsConstructor
@Getter
public enum MenuOption {
  SHOW_PRODUCTS(1, "Show all products"),
  SHOW_PRODUCTS_BY_TYPE(2, "Show products by type"),
  ADMIN_PANEL(3, "Admin panel"),
  EXIT(0, "Exit");

  private final int number;
  private final String description;

  public static Optional<MenuOption> fromNumber(int number) {
    for (MenuOption m : values()) {
      if (number == m.getNumber()) {
        return Optional.of(m);
      }
    }
    return Optional.empty();
  }
}