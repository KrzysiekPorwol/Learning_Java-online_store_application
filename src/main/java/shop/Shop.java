package shop;

import shop.cli.*;
import shop.domain.product.ProductType;
import shop.domain.user.Role;
import shop.domain.user.User;
import shop.dto.CreateProductCommand;
import shop.exception.PersistenceException;
import shop.repository.cartRepository.CartRepository;
import shop.repository.cartRepository.impl.InMemoryCartRepositoryImpl;
import shop.repository.orderRepository.OrderRepository;
import shop.repository.orderRepository.impl.JsonOrderRepositoryImpl;
import shop.repository.productRepository.ProductRepository;
import shop.repository.productRepository.impl.JsonProductRepositoryImpl;
import shop.repository.userRepository.UserRepository;
import shop.repository.userRepository.impl.JsonUserRepositoryImpl;
import shop.service.cartService.CartService;
import shop.service.cartService.impl.CartServiceImpl;
import shop.service.discount.DiscountPolicy;
import shop.service.discount.DiscountTier;
import shop.service.discount.TieredDiscountPolicy;
import shop.service.orderService.OrderService;
import shop.service.orderService.impl.OrderServiceImpl;
import shop.service.productService.InventoryService;
import shop.service.productService.ProductService;
import shop.service.productService.impl.InventoryServiceImpl;
import shop.service.productService.impl.ProductServiceImpl;
import shop.service.userService.UserService;
import shop.service.userService.impl.UserServiceImpl;
import tools.jackson.databind.SerializationFeature;
import tools.jackson.databind.json.JsonMapper;

import java.math.BigDecimal;
import java.nio.file.Path;
import java.time.Clock;
import java.util.List;
import java.util.Scanner;

public class Shop {

  private final static User ADMIN = User.of("Admin", "Admin@Gmail.com", "Radlin", "Sosnowa", Role.ADMIN);

  private final static Path PATH_PRODUCTS = Path.of("data", "products.json");
  private final static Path PATH_ORDERS = Path.of("data", "orders.json");
  private final static Path PATH_USERS = Path.of("data", "users.json");

  private final static JsonMapper MAPPER = JsonMapper.builder()
      .enable(SerializationFeature.INDENT_OUTPUT)
      .build();

  private final static List<DiscountTier> DISCOUNT_TIERS = List.of(
      new DiscountTier(new BigDecimal("5000"), new BigDecimal("10"))
  );

  static void main() {
    ProductRepository productRepository;
    UserRepository userRepository;
    OrderRepository orderRepository;
    CartRepository cartRepository;

    try {
      productRepository = new JsonProductRepositoryImpl(PATH_PRODUCTS, MAPPER);
      userRepository = new JsonUserRepositoryImpl(PATH_USERS, MAPPER);
      orderRepository = new JsonOrderRepositoryImpl(PATH_ORDERS, MAPPER);
      cartRepository = new InMemoryCartRepositoryImpl();
    } catch (PersistenceException e) {
      System.err.println(e.getMessage());
      return;
    }

    ProductService productService = new ProductServiceImpl(productRepository);
    InventoryService inventoryService = new InventoryServiceImpl(productRepository);
    UserService userService = new UserServiceImpl(userRepository);
    DiscountPolicy discountPolicy = new TieredDiscountPolicy(DISCOUNT_TIERS);
    CartService cartService = new CartServiceImpl(cartRepository, productRepository, discountPolicy);
    OrderService orderService = new OrderServiceImpl(
        orderRepository, userRepository, cartRepository, inventoryService, discountPolicy, Clock.systemUTC());

    Session session = new Session();

    try {
      userRepository.save(ADMIN);
      if (productService.findAll().isEmpty()) {
        addSampleProducts(productService);
      }
    } catch (PersistenceException e) {
      System.err.println(e.getMessage());
      return;
    }

    Scanner scanner = new Scanner(System.in);
    ConsoleReader consoleReader = new ConsoleReader(scanner);

    ProductMenu productMenu = new ProductMenu(consoleReader, productService);
    AdminMenu adminMenu = new AdminMenu(consoleReader, productService, inventoryService, orderService);
    AccountMenu accountMenu = new AccountMenu(consoleReader, userService, session);
    CartMenu cartMenu = new CartMenu(consoleReader, session, cartService, productService);
    OrderMenu orderMenu = new OrderMenu(consoleReader, session, orderService);

    ShopMenu shopMenu = new ShopMenu(consoleReader, productMenu, adminMenu, accountMenu, cartMenu, orderMenu, session);

    System.out.println("Welcome in my online shop! ");
    shopMenu.showMenu();
  }

  private static void addSampleProducts(ProductService productService) {
    productService.add(new CreateProductCommand(ProductType.LAPTOP, "Lenovo ThinkPad T14", new BigDecimal("4999.00"), 10));
    productService.add(new CreateProductCommand(ProductType.LAPTOP, "MacBook Air M3", new BigDecimal("5499.00"), 5));
    productService.add(new CreateProductCommand(ProductType.SMARTPHONE, "Samsung Galaxy S24", new BigDecimal("3799.00"), 15));
    productService.add(new CreateProductCommand(ProductType.SMARTPHONE, "iPhone 15", new BigDecimal("4299.00"), 8));
    productService.add(new CreateProductCommand(ProductType.ELECTRONIC, "Sony WH-1000XM5", new BigDecimal("1299.00"), 20));
  }
}
