package shop.validation;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import shop.exception.ValidationException;

import java.util.List;
import java.util.regex.Pattern;


@NoArgsConstructor(access = AccessLevel.PRIVATE)
public final class Validator {

  private static final Pattern EMAIL_PATTERN = Pattern.compile(
      "^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$"
  );

  public static <T> T requireNonNull(T value, String fieldName) {
    if (value == null) {
      throw new IllegalArgumentException(fieldName + " cannot be null");
    }
    return value;
  }

  public static <T extends Comparable<T>> T requireGreaterThan(T value, T min, String fieldName) {
    requireNonNull(value, fieldName);
    if (value.compareTo(min) <= 0) {
      throw ValidationException.mustBeGreaterThan(fieldName, min);
    }
    return value;
  }

  public static <T extends Comparable<T>> T requireAtLeast(T value, T min, String fieldName) {
    requireNonNull(value, fieldName);
    if (value.compareTo(min) < 0) {
      throw ValidationException.mustBeAtLeast(fieldName, min);
    }
    return value;
  }

  public static void requireMinLength(String value, int min, String fieldName) {
    requireNonNull(value, fieldName);
    if (value.strip().length() < min) {
      throw ValidationException.tooShort(fieldName, min);
    }
  }

  public static String requireNonBlank(String value, String fieldName) {
    requireNonNull(value, fieldName);
    if (value.isBlank()) {
      throw ValidationException.blank(fieldName);
    }
    return value;
  }

  public static <T> List<T> requireNonEmptyList(List<T> value, String fieldName) {
    requireNonNull(value, fieldName);
    if (value.isEmpty()) {
      throw ValidationException.empty(fieldName);
    }
    return value;
  }

  public static String validateValue(String value, int minLength, String fieldName) {
    Validator.requireMinLength(value, minLength, fieldName);
    return value.strip();
  }

  public static String validateEmail(String email) {
    if (email == null || email.isBlank()) {
      throw ValidationException.blank("email");
    }
    String trimmed = email.toLowerCase().strip();
    if (!EMAIL_PATTERN.matcher(trimmed).matches()) {
      throw ValidationException.inCorrect(email);
    }
    return trimmed;
  }
}
