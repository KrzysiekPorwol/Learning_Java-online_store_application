package shop.validation;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;
import shop.exception.ValidationException;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class ValidatorTest {

  @ParameterizedTest(name = "valid email: ''{0}''")
  @ValueSource(strings = {"krzysztof@x.pl", "krzysztof.ibisz@sklep.com.pl", "a_b+c@example.com"})
  void shouldAcceptValidEmail(String email) {
    String result = Validator.validateEmail(email);

    assertThat(result).isEqualTo(email);
  }

  @ParameterizedTest(name = "invalid email: ''{0}''")
  @ValueSource(strings = {"krzysztof", "krzysztof@", "@x.pl", "krzysztof@x", "krzysztof x@x.pl", "krzysztof@@x.pl"})
  void shouldRejectInvalidEmail(String email) {
    assertThatThrownBy(() -> Validator.validateEmail(email))
        .isInstanceOf(ValidationException.class)
        .hasMessageContaining(email);
  }

  @ParameterizedTest(name = "blank email: ''{0}''")
  @NullAndEmptySource
  @ValueSource(strings = {"   "})
  void shouldRejectBlankEmail(String email) {
    assertThatThrownBy(() -> Validator.validateEmail(email))
        .isInstanceOf(ValidationException.class)
        .hasMessage("email cannot be blank");
  }

  @Test
  void shouldReturnEmailInLowerCaseWithoutSurroundingSpaces() {
    String result = Validator.validateEmail("  Krzysztof@X.PL  ");

    assertThat(result).isEqualTo("krzysztof@x.pl");
  }

  @Test
  void shouldReturnSameValueWhenNotNull() {
    Object value = new Object();

    Object result = Validator.requireNonNull(value, "field");

    assertThat(result).isSameAs(value); //isSameAs - sprawdza referencje a equal wartość.
  }

  @Test
  void shouldThrowWhenValueIsNull() {
    assertThatThrownBy(() -> Validator.requireNonNull(null, "field"))
        .isInstanceOf(IllegalArgumentException.class)
        .hasMessage("field cannot be null");
  }
}
