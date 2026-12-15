package shop.mapper;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import shop.domain.cart.Cart;
import shop.domain.cart.CartItem;
import shop.dto.CartDto;
import shop.dto.CartItemDto;

import java.util.List;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public final class CartMapper {

  public static CartDto toDto(Cart cart) {
    List<CartItemDto> items = cart.getCartItems().stream()
        .map(CartMapper::toItemDto)
        .toList();
    return new CartDto(items, cart.total());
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
