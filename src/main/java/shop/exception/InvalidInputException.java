package shop.exception;

public class InvalidInputException extends ShopException {
  public InvalidInputException(String message) {
    super("Invalid input: " + message);
  }
}
