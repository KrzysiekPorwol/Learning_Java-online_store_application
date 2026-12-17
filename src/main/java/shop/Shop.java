package shop;

import shop.domain.product.ProductType;
import shop.domain.user.Role;
import shop.domain.user.User;
import shop.dto.CreateProductCommand;
import shop.repository.cartRepository.CartRepository;
import shop.repository.cartRepository.impl.InMemoryCartRepositoryImpl;
import shop.repository.orderRepository.OrderRepository;
import shop.repository.orderRepository.impl.InMemoryOrderRepositoryImpl;
import shop.repository.productRepository.ProductRepository;
import shop.repository.productRepository.impl.InMemoryProductRepositoryImpl;
import shop.repository.userRepository.UserRepository;
import shop.repository.userRepository.impl.InMemoryUserRepositoryImpl;
import shop.service.cartService.CartService;
import shop.service.cartService.impl.CartServiceImpl;
import shop.service.orderService.OrderService;
import shop.service.orderService.impl.OrderServiceImpl;
import shop.service.productService.InventoryService;
import shop.service.productService.ProductService;
import shop.service.productService.impl.InventoryServiceImpl;
import shop.service.productService.impl.ProductServiceImpl;
import shop.service.userService.UserService;
import shop.service.userService.impl.UserServiceImpl;
import shop.cli.*;
import shop.cli.Session;

import java.math.BigDecimal;
import java.time.Clock;
import java.util.Scanner;

public class Shop {

  private final static User ADMIN = User.of("Admin", "Admin@Gmail.com", "Radlin", "Sosnowa", Role.ADMIN);

  static void main() {

    ProductRepository productRepository = new InMemoryProductRepositoryImpl();
    UserRepository userRepository = new InMemoryUserRepositoryImpl();
    CartRepository cartRepository = new InMemoryCartRepositoryImpl();
    OrderRepository orderRepository = new InMemoryOrderRepositoryImpl();

    ProductService productService = new ProductServiceImpl(productRepository);
    InventoryService inventoryService = new InventoryServiceImpl(productRepository);
    UserService userService = new UserServiceImpl(userRepository);
    CartService cartService = new CartServiceImpl(cartRepository, productRepository);
    OrderService orderService = new OrderServiceImpl(orderRepository, userRepository, cartRepository, inventoryService, Clock.systemUTC());

    userRepository.save(ADMIN);

    Session session = new Session();

    addSampleProducts(productService);

    Scanner scanner = new Scanner(System.in);
    ConsoleReader consoleReader = new ConsoleReader(scanner);


    ProductMenu productMenu = new ProductMenu(consoleReader, productService);
    AdminMenu adminMenu = new AdminMenu(consoleReader, productService, inventoryService);
    AccountMenu accountMenu = new AccountMenu(consoleReader, userService, session);
    CartMenu cartMenu = new CartMenu(consoleReader, session, cartService, productService);
    OrderMenu orderMenu = new OrderMenu(consoleReader, session, orderService);

    ShopMenu shopMenu = new ShopMenu(consoleReader, productMenu, adminMenu, accountMenu, cartMenu, orderMenu, session);

    System.out.println("Welcome in my online shop! ");
    shopMenu.showMenu();
  }

  // dane naa czas kiedy nie ma json/do pliku itd
  private static void addSampleProducts(ProductService productService) {
    productService.add(new CreateProductCommand(ProductType.LAPTOP, "Lenovo ThinkPad T14", new BigDecimal("4999.00"), 10));
    productService.add(new CreateProductCommand(ProductType.LAPTOP, "MacBook Air M3", new BigDecimal("5499.00"), 5));
    productService.add(new CreateProductCommand(ProductType.SMARTPHONE, "Samsung Galaxy S24", new BigDecimal("3799.00"), 15));
    productService.add(new CreateProductCommand(ProductType.SMARTPHONE, "iPhone 15", new BigDecimal("4299.00"), 8));
    productService.add(new CreateProductCommand(ProductType.ELECTRONIC, "Sony WH-1000XM5", new BigDecimal("1299.00"), 20));
  }
}
