package shop.mapper;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import shop.domain.cart.Cart;
import shop.domain.cart.CartItem;
import shop.dto.CartDto;
import shop.dto.CartItemDto;

import java.math.BigDecimal;
import java.util.List;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public final class CartMapper {

  public static CartDto toDto(Cart cart, BigDecimal discount) {
    List<CartItemDto> items = cart.getCartItems().stream()
        .map(CartMapper::toItemDto)
        .toList();
    BigDecimal subtotal = cart.total();
    return new CartDto(items, subtotal, discount, subtotal.subtract(discount));
  }

  private static CartItemDto toItemDto(CartItem item) {
    return new CartItemDto(
        item.product().getId(),
        item.product().getName(),
        item.productConfiguration().description(),
        item.quantity(),
        item.lineTotal());
  }
}
