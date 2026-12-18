package shop.exception;

public class EmptyCartException extends ShopException {

  public EmptyCartException() {
    super("Your cart is empty");
  }
}
