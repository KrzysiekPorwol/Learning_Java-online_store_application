package shop.ui;

import org.junit.jupiter.api.Test;
import shop.domain.users.Role;
import shop.dto.AddressDto;
import shop.dto.UserDto;
import shop.exception.AccessDeniedException;
import shop.validation.Validator;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class SessionTest {

  private final Session session = new Session();
  private final static UserDto VALID_USER_DTO = new UserDto(
      "Jan Kowalski",
      "test@gmail.com",
      new AddressDto("Warszawa", "Sosnowa"),
      Role.CUSTOMER
  );
  private final static UserDto ADMIN_USER_DTO = new UserDto(
      "Anna Nowak",
      "admin@gmail.com",
      new AddressDto("Warszawa", "Sosnowa"),
      Role.ADMIN
  );

  @Test
  void shouldHaveNoLoggedUserAtStart() {

    Optional<UserDto> result = session.getLoggedUser();

    assertThat(result).isEqualTo(Optional.empty());
  }

  @Test
  void shouldReturnLoggedUserAfterLogin() {

    session.login(VALID_USER_DTO);
    Optional<UserDto> result = session.getLoggedUser();

    assertThat(result).contains(VALID_USER_DTO);
  }

  @Test
  void shouldHaveNoLoggedUserAfterLogout() {
    session.login(VALID_USER_DTO);
    session.logout();

    Optional<UserDto> result = session.getLoggedUser();

    assertThat(result).isEmpty();
  }

  @Test
  void shouldThrowWhenLoginIsRequiredAndNobodyIsLoggedIn() {
    assertThatThrownBy(session::requireLoggedIn)
        .isInstanceOf(AccessDeniedException.class)
        .hasMessage(AccessDeniedException.notLoggedIn().getMessage());
  }

  @Test
  void shouldReturnLoggedUserWhenLoginIsRequired() {
    session.login(VALID_USER_DTO);

    UserDto result = session.requireLoggedIn();

    assertThat(result).isEqualTo(VALID_USER_DTO);
  }

  @Test
  void shouldThrowWhenAdminIsRequiredAndNobodyIsLoggedIn() {
    assertThatThrownBy(session::requireAdmin)
        .isInstanceOf(AccessDeniedException.class)
        .hasMessage(AccessDeniedException.notLoggedIn().getMessage());
  }

  @Test
  void shouldThrowWhenAdminIsRequiredAndCustomerIsLoggedIn() {
    session.login(VALID_USER_DTO);

    assertThatThrownBy(session::requireAdmin)
        .isInstanceOf(AccessDeniedException.class)
        .hasMessage(AccessDeniedException.adminRequired().getMessage());
  }

  @Test
  void shouldNotThrowWhenAdminIsRequiredAndAdminIsLoggedIn() {
    session.login(ADMIN_USER_DTO);

    assertThatCode(session::requireAdmin).doesNotThrowAnyException();
  }
}
