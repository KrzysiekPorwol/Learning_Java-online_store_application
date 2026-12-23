package shop.cli;

import lombok.RequiredArgsConstructor;
import shop.domain.product.ProductType;
import shop.dto.CreateProductCommand;
import shop.dto.OrderDto;
import shop.exception.InvalidInputException;
import shop.exception.ShopException;
import shop.service.orderService.OrderService;
import shop.service.productService.InventoryService;
import shop.service.productService.ProductService;
import shop.cli.options.AdminMenuOption;
import shop.cli.options.EditProductOption;

import java.math.BigDecimal;
import java.util.List;
import java.util.concurrent.CompletableFuture;

@RequiredArgsConstructor
public class AdminMenu {
  private final ConsoleReader consoleReader;
  private final ProductService productService;
  private final InventoryService inventoryService;
  private final OrderService orderService;

  public void showAdminMenu() {
    boolean repeat = true;
    do {
      printAdminMenu();
      try {
        AdminMenuOption choice = navigateAdminMenu();
        if (choice == AdminMenuOption.BACK) {
          repeat = false;
        }
      } catch (ShopException e) {
        System.out.println(e.getMessage());
      }
    } while (repeat);
  }

  private AdminMenuOption navigateAdminMenu() {
    int choice = consoleReader.readInt();
    AdminMenuOption option = AdminMenuOption.fromNumber(choice)
        .orElseThrow(() -> new InvalidInputException("wrong number"));
    switch (option) {
      case ADD_PRODUCT -> addProduct();
      case EDIT_PRODUCT -> editProduct();
      case REMOVE_PRODUCT ->  removeProduct();
      case PROCESS_ORDERS -> processOrders();
      case BACK -> {}
    }
    return option;
  }

  private void processOrders() {
    List<OrderDto> processedOrders = orderService.processOrders().stream()
        .map(CompletableFuture::join)
        .toList();
    if (processedOrders.isEmpty()) {
      System.out.println("No new orders to process.");
      return;
    }
    processedOrders.forEach(System.out::println);
    System.out.println("Processed orders: " + processedOrders.size());
  }

  private void printAdminMenu() {
    for (AdminMenuOption m : AdminMenuOption.values()) {
      System.out.println(m.getNumber() + " | " + m.getDescription());
    }
  }

  private void addProduct() {
    ConsolePrinter.printProductTypes();
    int choice = consoleReader.readInt();
    ProductType productType = ProductType
        .fromNumber(choice)
        .orElseThrow(() -> new InvalidInputException("wrong number"));
    System.out.println("Write product name: ");
    String name = consoleReader.readString();
    System.out.println("Write  base price: ");
    BigDecimal basePrice = consoleReader.readBigDecimal();
    System.out.println("Write  available items: ");
    int availableItems = consoleReader.readInt();
    CreateProductCommand command = new CreateProductCommand(productType, name, basePrice, availableItems);
    productService.add(command);
  }

  private void editProduct() {
    Long id = printProductAndAskForId();
    productService.findById(id);

    boolean repeat = true;
    do {
      System.out.println(productService.findById(id));
      printEditProductMenu();
      try {
        EditProductOption choice = navigateEditProductMenu(id);
        if (choice == EditProductOption.BACK) {
          repeat = false;
        }
      } catch (ShopException e) {
        System.out.println(e.getMessage());
      }
    } while (repeat);
  }

  private EditProductOption navigateEditProductMenu(Long id) {
    int choice = consoleReader.readInt();
    EditProductOption option = EditProductOption.fromNumber(choice)
        .orElseThrow(() -> new InvalidInputException("wrong number"));
    switch (option) {
      case EDIT_NAME -> editName(id);
      case EDIT_BASE_PRICE -> editBasePrice(id);
      case EDIT_STOCK -> editStock(id);
      case BACK -> {}
    }
    return option;
  }

  private void printEditProductMenu() {
    for (EditProductOption m : EditProductOption.values()) {
      System.out.println(m.getNumber() + " | " + m.getDescription());
    }
  }

  private void editName(Long id) {
    System.out.println("Write new name: ");
    String newName = consoleReader.readString();
    productService.editName(id, newName);
  }

  private void editBasePrice(Long id) {
    System.out.println("Write new base price: ");
    BigDecimal newBasePrice = consoleReader.readBigDecimal();
    productService.editBasePrice(id, newBasePrice);
  }

  private void editStock(Long id) {
    System.out.println("Write new available items: ");
    int newStock = consoleReader.readInt();
    inventoryService.setStock(id, newStock);
  }

  private void removeProduct() {
    Long id = printProductAndAskForId();
    productService.remove(id);
    productService.findAll().forEach(System.out::println);
  }

  private Long printProductAndAskForId () {
    productService.findAll().forEach(System.out::println);
    System.out.println("Enter product id: ");
    return (long) consoleReader.readInt();
  }
}
