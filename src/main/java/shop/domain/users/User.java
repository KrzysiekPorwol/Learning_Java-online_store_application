package shop.domain.users;

import lombok.AccessLevel;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import shop.validation.Validator;

@RequiredArgsConstructor(access = AccessLevel.PRIVATE)
@Getter
public class User {

  private final static int MIN_LENGTH = 3;

  private final String name;
  private final String email;
  private final Address address;
  private final Role role;

  public static User of(String name, String email, String city, String street) {
    return restore(name, email, city, street, Role.CUSTOMER);
  }

  public static User restore(String name, String email, String city, String street, Role role) {
    return new User(
        Validator.validateValue(name, MIN_LENGTH, "name"),
        Validator.validateEmail(email),
        new Address(Validator.validateValue(city, MIN_LENGTH, "city"), Validator.validateValue(street, MIN_LENGTH, "street")),
        Validator.requireNonNull(role, "role")
    );
  }
}
