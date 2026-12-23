package shop.domain.product.option;

import java.math.BigDecimal;

/**
 * Options chosen by the customer for a product, for example CPU, RAM and color of a laptop.
 *
 * <p>A new kind of product with its own options needs a new implementation,
 * the cart and the orders do not change.
 */
public interface ProductConfiguration {
  /**
   * Returns the total extra cost of the chosen options.
   *
   * @return amount added to the base price of the product, zero if the options are free
   */
  BigDecimal surcharge();
  /**
   * Describes the chosen options in a readable form. The text is also saved in the order.
   *
   * @return description shown to the customer
   */
  String description();
}
