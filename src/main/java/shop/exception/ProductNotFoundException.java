package shop.exception;

public class ProductNotFoundException extends ShopException {

  public ProductNotFoundException(Long productId) {
    super("Product not found with id: " + productId);
  }
}
