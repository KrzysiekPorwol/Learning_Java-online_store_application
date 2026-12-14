package shop.service.cartService;

import shop.dto.AddToCartCommand;
import shop.dto.CartDto;

public interface CartService {

  CartDto findByEmail(String email);

  void addProduct(String email, AddToCartCommand command);

}
