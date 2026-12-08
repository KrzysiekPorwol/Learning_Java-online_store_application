package shop.ui;

import lombok.RequiredArgsConstructor;
import shop.exception.InvalidInputException;
import shop.exception.ShopException;
import shop.service.ProductService;

@RequiredArgsConstructor
public class ShopMenu {

  private final ConsoleReader consoleReader;
  private final ProductService productService;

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
    int choice = consoleReader.readUserInputMenu();
    MenuOption option = MenuOption.fromNumber(choice).orElseThrow(() -> new InvalidInputException("wrong number"));
    switch (option) {
      case EXIT -> System.out.println("Bye!");
      case SHOW_PRODUCTS -> System.out.println("potem");
      case SHOW_PRODUCTS_BY_TYPE -> System.out.println("potem");
      case ADMIN_PANEL -> System.out.println("potem");
    }
    return option;
  }

  private void printMenu() {
    for (MenuOption m : MenuOption.values()) {
      System.out.println(m.getNumber() + " | " + m.getDescription());
    }
  }
}

