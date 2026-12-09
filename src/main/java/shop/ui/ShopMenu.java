package shop.ui;

import lombok.RequiredArgsConstructor;
import shop.exception.InvalidInputException;
import shop.exception.ShopException;
import shop.ui.options.MenuOption;

@RequiredArgsConstructor
public class ShopMenu {

  private final ConsoleReader consoleReader;
  private final ProductMenu productMenu;
  private final AdminMenu adminMenu;

  public void showMenu() {
    boolean repeat = true;
    do {
      printMenu();
      try {
        MenuOption choice = navigateMenu();
        if (choice == MenuOption.EXIT) {
          repeat = false;
        }
      } catch (ShopException e) {
        System.out.println(e.getMessage());
      }
    } while (repeat);
  }

  private MenuOption navigateMenu() {
    int choice = consoleReader.readInt();
    MenuOption option = MenuOption.fromNumber(choice).orElseThrow(() -> new InvalidInputException("wrong number"));
    switch (option) {
      case EXIT -> System.out.println("Bye!");
      case BROWSE_PRODUCTS -> productMenu.showProductMenu();
      case ADD_PRODUCT_TO_CART -> System.out.println("potem");
      case SHOW_CART -> System.out.println("potem");
      case LOG_IN -> System.out.println("potem");
      case ADMIN_PANEL -> adminMenu.showAdminMenu();
    }
    return option;
  }

  private void printMenu() {
    for (MenuOption m : MenuOption.values()) {
      System.out.println(m.getNumber() + " | " + m.getDescription());
    }
  }
}

