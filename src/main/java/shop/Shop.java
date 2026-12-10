package shop;

import shop.domain.products.ProductType;
import shop.dto.CreateProductCommand;
import shop.repository.productRepository.ProductRepository;
import shop.repository.productRepository.impl.InMemoryProductRepositoryImpl;
import shop.service.productService.InventoryService;
import shop.service.productService.ProductService;
import shop.service.productService.impl.InventoryServiceImpl;
import shop.service.productService.impl.ProductServiceImpl;
import shop.ui.AdminMenu;
import shop.ui.ConsoleReader;
import shop.ui.ProductMenu;
import shop.ui.ShopMenu;

import java.math.BigDecimal;
import java.util.Scanner;

public class Shop {

  static void main() {
    ProductRepository productRepository = new InMemoryProductRepositoryImpl();
    ProductService productService = new ProductServiceImpl(productRepository);
    InventoryService inventoryService = new InventoryServiceImpl(productRepository);

    addSampleProducts(productService);

    Scanner scanner = new Scanner(System.in);
    ConsoleReader consoleReader = new ConsoleReader(scanner);

    System.out.println("Welcome in my online shop! ");

    ProductMenu productMenu = new ProductMenu(consoleReader, productService);
    AdminMenu adminMenu = new AdminMenu(consoleReader, productService, inventoryService);

    ShopMenu shopMenu = new ShopMenu(consoleReader, productMenu, adminMenu);

    shopMenu.showMenu();
  }

  // Tymczasowe dane, dopóki nie ma panelu admina (a później zapisu do pliku)
  private static void addSampleProducts(ProductService productService) {
    productService.add(new CreateProductCommand(ProductType.LAPTOP, "Lenovo ThinkPad T14", new BigDecimal("4999.00"), 10));
    productService.add(new CreateProductCommand(ProductType.LAPTOP, "MacBook Air M3", new BigDecimal("5499.00"), 5));
    productService.add(new CreateProductCommand(ProductType.SMARTPHONE, "Samsung Galaxy S24", new BigDecimal("3799.00"), 15));
    productService.add(new CreateProductCommand(ProductType.SMARTPHONE, "iPhone 15", new BigDecimal("4299.00"), 8));
    productService.add(new CreateProductCommand(ProductType.ELECTRONIC, "Sony WH-1000XM5", new BigDecimal("1299.00"), 20));
  }
}
