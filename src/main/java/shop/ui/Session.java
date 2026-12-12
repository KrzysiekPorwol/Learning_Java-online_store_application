package shop.ui;

import shop.domain.users.Role;
import shop.dto.UserDto;
import shop.exception.AccessDeniedException;

import java.util.Optional;

public class Session {

  private UserDto loggedUser;

  void login(UserDto userDto) {
    loggedUser = userDto;
  }

  void logout() {
    loggedUser = null;
  }

  Optional<UserDto> getLoggedUser() {
    return Optional.ofNullable(loggedUser);
  }

  UserDto requireLoggedIn() {
    return getLoggedUser().orElseThrow(AccessDeniedException::notLoggedIn);
  }

  void requireAdmin() {
    if (requireLoggedIn().role() != Role.ADMIN) {
      throw AccessDeniedException.adminRequired();
    }
  }
}
