package shop.repository.userRepository.impl;

import org.junit.jupiter.api.Test;
import shop.domain.user.User;
import shop.repository.userRepository.UserRepository;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class InMemoryUserRepositoryImplTest {

  private final static String EMAIL = "krzysztof@x.pl";
  private final static String UNKNOWN_EMAIL = "unknown@x.pl";

  private final UserRepository repository = new InMemoryUserRepositoryImpl();
  private final User user = User.of("Krzysztof Ibisz", EMAIL, "Radlin", "Sosnowa");

  @Test
  void shouldFindUserByEmailAfterSave() {
    repository.save(user);

    Optional<User> result = repository.findByEmail(EMAIL);

    //containsSame to to samo co do equals isSameto - porownuje referencje a nie bezposrednio wartosci
    // z tym że contains dotyczy optionala.
    assertThat(result).containsSame(user);
  }

  @Test
  void shouldReturnEmptyWhenEmailIsUnknown() {
    repository.save(user);

    Optional<User> result = repository.findByEmail(UNKNOWN_EMAIL);

    assertThat(result).isEmpty();
  }

  @Test
  void shouldReturnTrueWhenEmailExists() {
    repository.save(user);

    boolean result = repository.existsByEmail(EMAIL);

    //isTrue fajne do sprawdzania typu zwracanego boolean
    assertThat(result).isTrue();
  }

  @Test
  void shouldReturnFalseWhenEmailDoesNotExist() {
    repository.save(user);

    boolean result = repository.existsByEmail(UNKNOWN_EMAIL);

    assertThat(result).isFalse();
  }

  @Test
  void shouldThrowWhenSavingNull() {
    assertThatThrownBy(() -> repository.save(null))
        .isInstanceOf(IllegalArgumentException.class)
        .hasMessage("User cannot be null");
  }

  @Test
  void shouldOverwriteUserWhenSavingSameEmailAgain() {
    User newUser = User.of("Dawid Sitek", EMAIL, "Radlin", "Sosnowa");
    repository.save(user);

    repository.save(newUser);

    assertThat(repository.findByEmail(EMAIL)).containsSame(newUser);
  }
}
