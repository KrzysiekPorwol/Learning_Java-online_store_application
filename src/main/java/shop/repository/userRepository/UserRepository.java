package shop.repository.userRepository;

import shop.domain.users.User;

public interface UserRepository {

  void save(User user);

  boolean existsByEmail(String email);
}