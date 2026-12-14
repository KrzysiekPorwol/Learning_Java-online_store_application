package shop.repository.cartRepository;

import shop.domain.cart.Cart;

import java.util.Optional;

public interface CartRepository {

  Optional<Cart> findByEmail(String email);

  void save(String email, Cart cart);
}
