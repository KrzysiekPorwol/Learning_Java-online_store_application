package shop.service.userService.impl;

import lombok.RequiredArgsConstructor;
import shop.domain.user.User;
import shop.dto.CreateUserCommand;
import shop.dto.UserDto;
import shop.exception.UserAlreadyExistsException;
import shop.exception.UserNotFoundException;
import shop.mapper.UserMapper;
import shop.repository.userRepository.UserRepository;
import shop.service.userService.UserService;
import shop.validation.Validator;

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
  public UserDto login(String email) {
    String validEmail = Validator.validateEmail(email);
    User user = userRepository.findByEmail(validEmail).orElseThrow(
        () -> new UserNotFoundException(email)
    );
    return UserMapper.toDto(user);
  }
}
