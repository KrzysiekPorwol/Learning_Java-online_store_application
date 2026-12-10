package shop.service.userService;

import shop.dto.CreateUserCommand;

public interface UserService {

  void register(CreateUserCommand command);

  void login(String email);
}
