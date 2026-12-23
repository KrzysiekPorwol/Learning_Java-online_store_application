package shop.service.discount;

import java.math.BigDecimal;

/**
 * Decides how much a customer saves on a purchase.
 *
 * <p>Used by both the cart and the order service, so the price shown in the cart
 * is calculated by the same rules as the price of the order.
 */
public interface DiscountPolicy {

  /**
   * Calculates the discount for the given amount.
   *
   * @param subtotal sum of all items before the discount
   * @return the amount to subtract from the subtotal (not the final price), zero if there is no discount
   */
  BigDecimal discountFor(BigDecimal subtotal);
}
