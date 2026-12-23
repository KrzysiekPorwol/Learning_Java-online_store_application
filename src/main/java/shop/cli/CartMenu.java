package shop.cli;

import lombok.RequiredArgsConstructor;
import shop.domain.product.option.Accessory;
import shop.domain.product.option.BatteryCapacity;
import shop.domain.product.option.Color;
import shop.domain.product.option.Cpu;
import shop.domain.product.option.Ram;
import shop.domain.product.option.impl.LaptopConfiguration;
import shop.domain.product.option.impl.SmartphoneConfiguration;
import shop.dto.AddToCartCommand;
import shop.domain.product.ProductType;
import shop.domain.product.option.ProductConfiguration;
import shop.domain.product.option.impl.ElectronicConfiguration;
import shop.dto.CartDto;
import shop.dto.ProductDto;
import shop.exception.InvalidInputException;
import shop.exception.ShopException;
import shop.service.cartService.CartService;
import shop.service.productService.ProductService;
import shop.cli.options.CartMenuOption;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

@RequiredArgsConstructor
public class CartMenu {

  private final ConsoleReader consoleReader;
  private final Session session;
  private final CartService cartService;
  private final ProductService productService;

  public void showCartMenu() {
    session.requireLoggedIn();

    boolean repeat = true;
    do {
      showCart();
      printCartMenu();
      try {
        CartMenuOption choice = navigateCartMenu();
        if (choice == CartMenuOption.BACK) {
          repeat = false;
        }
      } catch (ShopException e) {
        System.out.println(e.getMessage());
      }
    } while (repeat);
  }

  private CartMenuOption navigateCartMenu() {
    int choice = consoleReader.readInt();
    CartMenuOption option = CartMenuOption.fromNumber(choice)
        .orElseThrow(() -> new InvalidInputException("wrong number"));
    switch (option) {
      case ADD_PRODUCT -> addItemToCart();
      case REMOVE_PRODUCT -> removeItemFromCart();
      case BACK -> {
      }
    }
    return option;
  }

  private void printCartMenu() {
    for (CartMenuOption m : CartMenuOption.values()) {
      System.out.println(m.getNumber() + " | " + m.getDescription());
    }
  }

  private void removeItemFromCart() {
    String email = session.requireLoggedIn().email();
    CartDto cart = cartService.findByEmail(email);
    if (cart.items().isEmpty()) {
      System.out.println("Your cart is empty");
      return;
    }
    System.out.println("Enter item number: ");
    int index = readOptionIndex(cart.items().size());
    cartService.removeItem(email, index);
  }

  void addItemToCart() {
    String email = session.requireLoggedIn().email();
    showAllProducts();
    System.out.println("Enter product id: ");
    Long productId = (long) consoleReader.readInt();
    ProductDto product = productService.findById(productId);
    ProductConfiguration configuration = askForConfiguration(product.type());
    System.out.println("Enter quantity: ");
    int quantity = consoleReader.readInt();
    cartService.addProduct(email, new AddToCartCommand(productId, quantity, configuration));
  }

  private ProductConfiguration askForConfiguration(ProductType type) {
    return switch (type) {
      case ELECTRONIC -> new ElectronicConfiguration();
      case LAPTOP -> laptopConfiguration();
      case SMARTPHONE -> smartphoneConfiguration();
    };
  }

  private LaptopConfiguration laptopConfiguration() {
    Cpu cpu = chooseCpu();
    Ram ram = chooseRam();
    Color color = chooseColor();
    return new LaptopConfiguration(cpu, ram, color);
  }

  private SmartphoneConfiguration smartphoneConfiguration() {
    Color color = chooseColor();
    BatteryCapacity battery = chooseBattery();
    Set<Accessory> accessories = chooseAccessories();
    return new SmartphoneConfiguration(color, battery, accessories);
  }

  private Cpu chooseCpu() {
    System.out.println("Choose CPU: ");
    Cpu[] options = Cpu.values();
    Arrays.stream(options)
        .forEach(cpu -> System.out.println((cpu.ordinal() + 1) + " | " + cpu.getLabel()));
    int index = readOptionIndex(options.length);
    return options[index];
  }

  private Ram chooseRam() {
    System.out.println("Choose RAM: ");
    Ram[] options = Ram.values();
    Arrays.stream(options)
        .forEach(ram -> System.out.println((ram.ordinal() + 1) + " | " + ram.getLabel()));
    int index = readOptionIndex(options.length);
    return options[index];
  }

  private Color chooseColor() {
    System.out.println("Choose color: ");
    Color[] options = Color.values();
    Arrays.stream(options)
        .forEach(color -> System.out.println((color.ordinal() + 1) + " | " + color.getLabel()));
    int index = readOptionIndex(options.length);
    return options[index];
  }

  private BatteryCapacity chooseBattery() {
    System.out.println("Choose battery: ");
    BatteryCapacity[] options = BatteryCapacity.values();
    Arrays.stream(options)
        .forEach(battery -> System.out.println((battery.ordinal() + 1) + " | " + battery.getLabel()));
    int index = readOptionIndex(options.length);
    return options[index];
  }

  private Set<Accessory> chooseAccessories() {
    System.out.println("Choose accessories (one number at a time, 0 to finish): ");
    Accessory[] options = Accessory.values();
    Arrays.stream(options)
        .forEach(accessory -> System.out.println((accessory.ordinal() + 1) + " | " + accessory.getLabel()));
    System.out.println("0 | Finish");

    Set<Accessory> chosen = new HashSet<>();
    int choice = consoleReader.readInt();
    while (choice != 0) {
      if (choice < 1 || choice > options.length) {
        throw new InvalidInputException("wrong number");
      }
      Accessory accessory = options[choice - 1];
      chosen.add(accessory);
      System.out.println("Selected: " + accessory.getLabel());
      choice = consoleReader.readInt();
    }
    return chosen;
  }

  private int readOptionIndex(int optionsCount) {
    int choice = consoleReader.readInt();
    if (choice < 1 || choice > optionsCount) {
      throw new InvalidInputException("wrong number");
    }
    return choice - 1;
  }

  private void showCart() {
    String email = session.requireLoggedIn().email();
    System.out.println("!-- CART --!");
    printCart(cartService.findByEmail(email));
  }

  private void printCart(CartDto cartDto) {
    if (cartDto.items().isEmpty()) {
      System.out.println("Your cart is empty.");
      return;
    }
    cartDto.items().forEach(System.out::println);
    if (cartDto.discount().signum() > 0) {
      System.out.printf("SUBTOTAL: %.2f PLN%n", cartDto.subtotal());
      System.out.printf("DISCOUNT: -%.2f PLN%n", cartDto.discount());
    }
    System.out.printf("TOTAL: %.2f PLN%n", cartDto.total());
  }

  private void showAllProducts() {
    productService.findAll().forEach(System.out::println);
  }
}
