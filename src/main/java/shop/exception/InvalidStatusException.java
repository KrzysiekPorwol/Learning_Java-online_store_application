package shop.exception;

public class InvalidStatusException extends ShopException {
  public InvalidStatusException(String message) {
    super("Invalid status: " + message);
  }
}
