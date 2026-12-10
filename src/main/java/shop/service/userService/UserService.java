package shop.service.userService;

import shop.dto.CreateUserCommand;
import shop.dto.UserDto;

public interface UserService {

  void register(CreateUserCommand command);

  UserDto login(String email);
}
