package shop.exception;

public class UserNotFoundException extends ShopException {

  public UserNotFoundException(String userEmail) {
    super("Email not found: " + userEmail);
  }
}
