package shop.ui;

import shop.dto.UserDto;

import java.util.Optional;

public class Session {

  private UserDto loggedUser = null;

  void login(UserDto userDto) {
    loggedUser = userDto;
  }

  void logout() {
    loggedUser = null;
  }

  Optional<UserDto> getLoggedUser() {
    return Optional.ofNullable(loggedUser);
  }
}
