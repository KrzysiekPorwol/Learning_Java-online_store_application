package shop.service.discount;

import java.math.BigDecimal;

public interface DiscountPolicy {

  BigDecimal discountFor(BigDecimal subtotal);
}
