package shop.repository.cartRepository.impl;

import lombok.RequiredArgsConstructor;
import shop.domain.cart.Cart;
import shop.repository.cartRepository.CartRepository;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@RequiredArgsConstructor
public class InMemoryCartRepositoryImpl implements CartRepository {

  private final Map<String, Cart> carts = new HashMap<>();

  @Override
  public Optional<Cart> findByEmail(String email) {
    return Optional.ofNullable(carts.get(email));
  }

  @Override
  public void save(String email, Cart cart) {
    if (email == null || cart == null) {
      throw new IllegalArgumentException("email and cart cannot be null");
    }
    carts.put(email, cart);
  }
}
