package shop.service.productService;

import shop.domain.order.OrderLine;

import java.util.List;

/**
 * The only place allowed to change the stock of products.
 *
 * <p>Implementations must synchronize both methods, so that a purchase and a stock edit
 * cannot overwrite each other.
 */
public interface InventoryService {

  /**
   * Replaces the current stock of a product with a new value.
   *
   * @param productId id of the product
   * @param stock     new number of available items, zero or more
   * @throws shop.exception.ProductNotFoundException if the product does not exist
   * @throws shop.exception.ValidationException if the stock is negative
   */
  void setStock(Long productId, int stock);

  /**
   * Takes the ordered items off the stock.
   *
   * <p>Quantities of the same product in different configurations are added together.
   * All products are checked before anything changes, so if one of them is missing,
   * the stock of the others stays the same.
   *
   * @param lines items of the order
   * @throws shop.exception.OutOfStockException if there are not enough items of any product
   * @throws shop.exception.ProductNotFoundException if any product no longer exists
   */
  void reserve(List<OrderLine> lines);
}
