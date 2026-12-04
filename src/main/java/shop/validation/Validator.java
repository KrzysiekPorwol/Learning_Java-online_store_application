package shop.validation;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;


@NoArgsConstructor(access = AccessLevel.PRIVATE)
public final class Validator {

  public static <T> T requireNonNull(T value, String fieldName) {
    if (value == null) {
      throw new IllegalArgumentException(fieldName + " cannot be null");
    }
    return value;
  }

  public static <T extends Comparable<T>> T requireGreaterThan(T value, T min, String fieldName) {
    requireNonNull(value, fieldName);
    if (value.compareTo(min) <= 0) {
      throw new IllegalArgumentException(fieldName + " must be greater than " + min);
    }
    return value;
  }

  public static <T extends Comparable<T>> T requireAtLeast(T value, T min, String fieldName) {
    requireNonNull(value, fieldName);
    if (value.compareTo(min) < 0) {
      throw new IllegalArgumentException(fieldName + " must be at least " + min);
    }
    return value;
  }

  public static void requireMinLength(String value, int min, String fieldName) {
    requireNonNull(value, fieldName);
    if (value.strip().length() < min) {
      throw new IllegalArgumentException(fieldName + " must have at least " + min + " characters");
    }
  }

  public static String requireNonBlank(String value, String fieldName) {
    if (value == null || value.isBlank()) {
      throw new IllegalArgumentException(fieldName + " cannot be blank");
    }
    return value;
  }
}
