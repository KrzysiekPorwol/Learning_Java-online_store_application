package shop.ui;

import lombok.RequiredArgsConstructor;
import shop.exception.InvalidInputException;
import shop.exception.ShopException;
import shop.service.ProductService;
import shop.ui.options.MenuOption;
import shop.ui.options.ProductMenuOption;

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
      case BROWSE_PRODUCTS -> showProductMenu();
      case ADD_PRODUCT_TO_CART -> System.out.println("potem");
      case SHOW_CART -> System.out.println("potem");
      case LOG_IN -> System.out.println("potem");
      case ADMIN_PANEL -> System.out.println("potem");
    }
    return option;
  }

  private ProductMenuOption navigateProductMenu() {
    int choice = consoleReader.readUserInputMenu();
    ProductMenuOption option = ProductMenuOption.fromNumber(choice)
        .orElseThrow(() -> new InvalidInputException("wrong number"));
    switch (option) {
      case SHOW_ALL_PRODUCTS -> System.out.println("potem");
      case SHOW_CHOSEN_TYPE_PRODUCTS -> System.out.println("potem");
      case SHOW_PRODUCT_WITH_SPECIFIC_ID -> System.out.println("potem");
      case BACK -> {}
    }
    return option;
  }

  private void showProductMenu() {
    boolean repeat = true;
    do {
      printProductMenu();
      try {
        ProductMenuOption choice = navigateProductMenu();
        if (choice == ProductMenuOption.BACK) {
          repeat = false;
        }
      } catch (ShopException e) {
        System.out.println(e.getMessage());
      }
    } while (repeat);
  }


  private void printMenu() {
    for (MenuOption m : MenuOption.values()) {
      System.out.println(m.getNumber() + " | " + m.getDescription());
    }
  }

  private void printProductMenu() {
    for (ProductMenuOption m : ProductMenuOption.values()) {
      System.out.println(m.getNumber() + " | " + m.getDescription());
    }
  }
}

