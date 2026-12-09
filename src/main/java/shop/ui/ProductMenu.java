package shop.ui;

import lombok.RequiredArgsConstructor;
import shop.domain.ProductType;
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
    int choice = consoleReader.readInt();
    ProductMenuOption option = ProductMenuOption.fromNumber(choice)
        .orElseThrow(() -> new InvalidInputException("wrong number"));
    switch (option) {
      case SHOW_ALL_PRODUCTS -> showAllProducts();
      case SHOW_CHOSEN_TYPE_PRODUCTS -> showChosenTypeProducts();
      case SHOW_PRODUCT_WITH_SPECIFIC_ID -> showProductWithSpecificId();
      case BACK -> {}
    }
    return option;
  }

  private void printProductMenu() {
    for (ProductMenuOption m : ProductMenuOption.values()) {
      System.out.println(m.getNumber() + " | " + m.getDescription());
    }
  }

  private void showAllProducts() {
    productService.findAll().forEach(System.out::println);
  }

  private void showChosenTypeProducts() {
    printProductTypes();
    int choice = consoleReader.readInt();
    ProductType option = ProductType
        .fromNumber(choice)
        .orElseThrow(() -> new InvalidInputException("wrong number"));
    productService.findByType(option).forEach(System.out::println);
  }

  private void showProductWithSpecificId() {
    System.out.println("Enter product id: ");
    Long choice = (long) consoleReader.readInt();
    System.out.println(productService.findById(choice));
  }

  static void printProductTypes() {
    for (ProductType m : ProductType.values()) {
      System.out.println(m.getNumber() + " | " + m.getDescription());
    }
  }
}
