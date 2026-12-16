package shop.cli;

import lombok.RequiredArgsConstructor;
import shop.cli.options.OrderMenuOption;
import shop.domain.order.Order;
import shop.dto.OrderDto;
import shop.dto.UserDto;
import shop.exception.InvalidInputException;
import shop.exception.ShopException;
import shop.service.orderService.OrderService;

import java.util.List;

@RequiredArgsConstructor
public class OrderMenu {

  private final ConsoleReader consoleReader;
  private final Session session;
  private final OrderService orderService;

  public void showOrderMenu() {
    session.requireLoggedIn();

    boolean repeat = true;
    do {
      printOrderMenu();
      try {
        OrderMenuOption choice = navigateOrderMenu();
        if (choice == OrderMenuOption.BACK) {
          repeat = false;
        }
      } catch (ShopException e) {
        System.out.println(e.getMessage());
      }
    } while (repeat);
  }

  private OrderMenuOption navigateOrderMenu() {
    int choice = consoleReader.readInt();
    OrderMenuOption option = OrderMenuOption.fromNumber(choice)
        .orElseThrow(() -> new InvalidInputException("wrong number"));
    switch (option) {
      case PLACE_ORDER -> placeOrder();
      case SHOW_MY_ORDERS -> showMyOrders();
      case BACK -> {
      }
    }
    return option;
  }

  private void printOrderMenu() {
    for (OrderMenuOption m : OrderMenuOption.values()) {
      System.out.println(m.getNumber() + " | " + m.getDescription());
    }
  }

  private void placeOrder() {
    UserDto userDto = session.requireLoggedIn();
    OrderDto orderDto = orderService.placeOrder(userDto.email());
    System.out.println("Order placed!");
    System.out.println(orderDto);
  }

  private void showMyOrders() {
    UserDto userDto = session.requireLoggedIn();
    List<OrderDto> orders = orderService.findOrdersByEmail(userDto.email());
    orders.forEach(System.out::println);
  }
}
