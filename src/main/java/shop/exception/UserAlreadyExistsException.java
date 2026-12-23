package shop.exception;

public class UserAlreadyExistsException extends ShopException {

  public UserAlreadyExistsException(String userEmail) {
    super("User already exists: " + userEmail);
  }
}
