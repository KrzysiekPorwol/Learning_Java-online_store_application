package shop.cli.options;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.util.Optional;

@RequiredArgsConstructor
@Getter
public enum MenuOption {
  BROWSE_PRODUCTS(1, "Show products"),
  ADD_PRODUCT_TO_CART(2, "Add product to cart"),
  SHOW_CART(3, "Show cart"),
  LOG_IN(4, "Log in"),
  REGISTER(5, "Register account"),
  ADMIN_PANEL(6, "Admin panel"),
  LOGOUT(7, "Logout"),
  ORDERS(8, "Orders"),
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
