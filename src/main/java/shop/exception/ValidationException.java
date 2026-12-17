package shop.exception;

public class ValidationException extends ShopException {

  private ValidationException(String message) {
    super(message);
  }

  public static ValidationException mustBeGreaterThan(String fieldName, Object min) {
    return new ValidationException(fieldName + " must be greater than " + min);
  }

  public static ValidationException mustBeAtLeast(String fieldName, Object min) {
    return new ValidationException(fieldName + " must be at least " + min);
  }

  public static ValidationException tooShort(String fieldName, int minLength) {
    return new ValidationException(fieldName + " must have at least " + minLength + " characters");
  }

  public static ValidationException blank(String fieldName) {
    return new ValidationException(fieldName + " cannot be blank");
  }

  public static ValidationException inCorrect(String fieldName) {
    return new ValidationException("Incorrect email: " + fieldName);
  }

  public static ValidationException empty(String fieldName) {
    return new ValidationException(fieldName + " cannot be empty");
  }
}
