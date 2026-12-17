package shop.domain.cart;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class Cart {

  private final List<CartItem> cartItems = new ArrayList<>();

  public void addProduct(CartItem newItem) {
    Optional<CartItem> existing = cartItems.stream()
        .filter(item -> item.isSamePosition(newItem))
        .findFirst();

    if (existing.isPresent()) {
      CartItem oldItem = existing.get();
      CartItem merged = oldItem.changeQuantity(oldItem.quantity() + newItem.quantity());
      cartItems.set(cartItems.indexOf(oldItem), merged);
    } else {
      cartItems.add(newItem);
    }
  }

  public void removeItem(int index) {
    cartItems.remove(index);
  }

  public void clearCart() {
    cartItems.clear();
  }

  public List<CartItem> getCartItems() {
    return List.copyOf(cartItems);
  }

  public BigDecimal total() {
    return cartItems.stream()
        .map(CartItem::lineTotal)
        .reduce(BigDecimal.ZERO, BigDecimal::add);
  }

  public int quantityOf(Long productId) {
    return cartItems.stream()
        .filter(
            cartItem -> cartItem.product().getId().equals(productId))
        .mapToInt(CartItem::quantity)
        .sum();
  }
}
