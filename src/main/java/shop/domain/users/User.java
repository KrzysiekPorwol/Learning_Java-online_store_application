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
    return new User(
        Validator.validateName(name, MIN_LENGTH),
        Validator.validateEmail(email),
        new Address(Validator.validateName(city, MIN_LENGTH), Validator.validateName(street, MIN_LENGTH)),
        Role.CUSTOMER
    );
  }
}
