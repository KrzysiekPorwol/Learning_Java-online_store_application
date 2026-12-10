package shop.service.userService.impl;

import lombok.RequiredArgsConstructor;
import shop.domain.users.User;
import shop.dto.CreateUserCommand;
import shop.exception.UserAlreadyExistsException;
import shop.repository.userRepository.UserRepository;
import shop.service.userService.UserService;

@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

  private final UserRepository userRepository;

  @Override
  public void register(CreateUserCommand command) {
    User newUser = User.of(command.name(), command.email(), command.addressDto().city(), command.addressDto().street());
    if (userRepository.existsByEmail(newUser.getEmail())) {
      throw new UserAlreadyExistsException(newUser.getEmail());
    }
    userRepository.save(newUser);
  }

  @Override
  public void login(String email) {
  }
}