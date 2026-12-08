package shop.validation;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import shop.exception.ValidationException;


@NoArgsConstructor(access = AccessLevel.PRIVATE)
public final class Validator {

  public static <T> void requireNonNull(T value, String fieldName) {
    if (value == null) {
      throw new IllegalArgumentException(fieldName + " cannot be null");
    }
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
}
