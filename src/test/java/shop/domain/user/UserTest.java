package shop.domain.user;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.EnumSource;
import shop.exception.ValidationException;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.assertAll;

class UserTest {

  private final static String VALID_NAME = "Krzysztof Ibisz";
  private final static String VALID_EMAIL = "test@gmail.pl";
  private final static String VALID_CITY = "Radlin";
  private final static String VALID_STREET = "Sosnowa";

  @Test
  void shouldCreateCustomerWhenDataIsValid() {
    User user = User.of(VALID_NAME, VALID_EMAIL, VALID_CITY, VALID_STREET);

    assertAll(
        () -> assertThat(user.getName()).isEqualTo(VALID_NAME),
        () -> assertThat(user.getEmail()).isEqualTo(VALID_EMAIL),
        () -> assertThat(user.getAddress().getCity()).isEqualTo(VALID_CITY),
        () -> assertThat(user.getAddress().getStreet()).isEqualTo(VALID_STREET),
        () -> assertThat(user.getRole()).isEqualTo(Role.CUSTOMER)
    );
  }

  @Test
  void shouldStoreEmailInLowerCaseWithoutSurroundingSpaces() {
    User user = User.of(VALID_NAME, "  Krzysztof@X.PL  ", VALID_CITY, VALID_STREET);

    assertThat(user.getEmail()).isEqualTo("krzysztof@x.pl");
  }

  @Test
  void shouldStripNameAndAddress() {
    User user = User.of("  Krzysztof Ibisz  ", VALID_EMAIL, "  Radlin  ", "  Sosnowa  ");

    assertAll(
        () -> assertThat(user.getName()).isEqualTo("Krzysztof Ibisz"),
        () -> assertThat(user.getAddress().getCity()).isEqualTo("Radlin"),
        () -> assertThat(user.getAddress().getStreet()).isEqualTo("Sosnowa")
    );
  }

  @Test
  void shouldThrowWhenEmailIsInvalid() {
    assertThatThrownBy(() -> User.of(VALID_NAME, "krzysztof@", VALID_CITY, VALID_STREET))
        .isInstanceOf(ValidationException.class);
  }

  @ParameterizedTest(name = "name: ''{0}'', city: ''{1}'', street: ''{2}''")
  @CsvSource({
      "Ja,  Radlin, Sosnowa",
      "Krzysztof Ibisz, Ra,     Sosnowa",
      "Krzysztof Ibisz, Radlin, So"
  })
  void shouldThrowWithFieldNameWhenValueIsTooShort(String name, String city, String street) {
    assertThatThrownBy(() -> User.of(name, VALID_EMAIL, city, street))
        .isInstanceOf(ValidationException.class);
  }

  @ParameterizedTest(name = "restored role: {0}")
  @EnumSource(Role.class)
  void shouldKeepRoleGivenToOf(Role role) {
    User user = User.of(VALID_NAME, VALID_EMAIL, VALID_CITY, VALID_STREET, role);
    assertThat(user.getRole()).isEqualTo(role);
  }

  @Test
  void shouldThrowWhenRestoringWithNullRole() {
    assertThatThrownBy(() -> User.of(VALID_NAME, VALID_EMAIL, VALID_CITY, VALID_STREET, null))
        .isInstanceOf(IllegalArgumentException.class);
  }
}
