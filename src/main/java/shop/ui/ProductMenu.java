package shop.ui;

import lombok.RequiredArgsConstructor;
import shop.exception.InvalidInputException;
import shop.exception.ShopException;
import shop.service.ProductService;
import shop.ui.options.ProductMenuOption;

@RequiredArgsConstructor
public class ProductMenu {

  private final ConsoleReader consoleReader;
  private final ProductService productService;


  public void showProductMenu() {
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

  private void printProductMenu() {
    for (ProductMenuOption m : ProductMenuOption.values()) {
      System.out.println(m.getNumber() + " | " + m.getDescription());
    }
  }
}
