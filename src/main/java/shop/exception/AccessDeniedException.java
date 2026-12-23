package shop.exception;

public class AccessDeniedException extends ShopException {
  private AccessDeniedException(String message) {
    super(message);
  }

  public static AccessDeniedException notLoggedIn() {
    return new AccessDeniedException("please log in first");
  }

  public static AccessDeniedException adminRequired() {
    return new AccessDeniedException("this option is available only to the admin, no for users");
  }
}
