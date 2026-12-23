package shop.service.orderService;

import shop.dto.OrderDto;

import java.util.List;
import java.util.concurrent.CompletableFuture;

/**
 * Turns carts into orders and processes them.
 */
public interface OrderService {

  /**
   * Places an order for everything in the customer's cart.
   *
   * <p>Prices and the discount are fixed at this moment, later changes do not affect the order.
   * The items are taken off the stock and the cart is cleared.
   *
   * @param email email of the logged-in customer
   * @return the new order with status NEW
   * @throws shop.exception.UserNotFoundException if there is no such customer
   * @throws shop.exception.EmptyCartException if the cart is empty or does not exist
   * @throws shop.exception.OutOfStockException if there are not enough items in stock
   */
  OrderDto placeOrder(String email);

  /**
   * Finds all orders of one customer.
   *
   * @param email email of the customer
   * @return orders of the customer, an empty list if there are none
   */
  List<OrderDto> findOrdersByEmail(String email);

  /**
   * Starts processing all orders with status NEW, each one asynchronously.
   *
   * <p>The method does not wait for the results. Every order is completed and gets an invoice
   * in its own task, so the caller has to join the returned futures to get the finished orders.
   *
   * @return one future for each order, an empty list if there are no new orders
   */
  List<CompletableFuture<OrderDto>> processOrders();
}
