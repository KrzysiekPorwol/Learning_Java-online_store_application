package shop.service.cartService.impl;

import lombok.RequiredArgsConstructor;
import shop.domain.cart.Cart;
import shop.domain.cart.CartItem;
import shop.domain.product.Product;
import shop.dto.AddToCartCommand;
import shop.dto.CartDto;
import shop.exception.ProductNotFoundException;
import shop.mapper.CartMapper;
import shop.repository.cartRepository.CartRepository;
import shop.repository.productRepository.ProductRepository;
import shop.service.cartService.CartService;

@RequiredArgsConstructor
public class CartServiceImpl implements CartService {

  private final CartRepository cartRepository;
  private final ProductRepository productRepository;

  @Override
  public CartDto findByEmail(String email) {
    Cart cart = cartRepository.findByEmail(email).orElseGet(Cart::new);
    return CartMapper.toDto(cart);
  }

  @Override
  public void addProduct(String email, AddToCartCommand command) {
    Product product = productRepository.findById(command.productId())
        .orElseThrow(() -> new ProductNotFoundException(command.productId()));
    Cart cart = cartRepository.findByEmail(email).orElseGet(Cart::new);

    cart.addProduct(CartItem.of(product, command.configuration(), command.quantity()));
    cartRepository.save(email, cart);
  }
}
