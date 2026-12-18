package shop.cli;

import lombok.RequiredArgsConstructor;
import shop.exception.InvalidInputException;
import shop.exception.PersistenceException;
import shop.exception.ShopException;
import shop.cli.options.MenuOption;

@RequiredArgsConstructor
public class ShopMenu {

  private final ConsoleReader consoleReader;
  private final ProductMenu productMenu;
  private final AdminMenu adminMenu;
  private final AccountMenu accountMenu;
  private final CartMenu cartMenu;
  private final OrderMenu orderMenu;
  private final Session session;

  public void showMenu() {
    boolean repeat = true;
    do {
      printMenu();
      try {
        MenuOption choice = navigateMenu();
        if (choice == MenuOption.EXIT) {
          repeat = false;
        }
      } catch (ShopException | PersistenceException e) {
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
      case ADD_PRODUCT_TO_CART -> cartMenu.addItemToCart();
      case SHOW_CART -> cartMenu.showCartMenu();
      case LOG_IN -> accountMenu.login();
      case REGISTER -> accountMenu.register();
      case ADMIN_PANEL -> {
        session.requireAdmin();
        adminMenu.showAdminMenu();
      }
      case LOGOUT -> accountMenu.logout();
      case ORDERS -> orderMenu.showOrderMenu();
    }
    return option;
  }

  private void printMenu() {
    for (MenuOption m : MenuOption.values()) {
      System.out.println(m.getNumber() + " | " + m.getDescription());
    }
  }
}

