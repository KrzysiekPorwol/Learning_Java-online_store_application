package shop.repository.userRepository;

import shop.domain.user.User;

import java.util.Optional;

public interface UserRepository {

  void save(User user);

  boolean existsByEmail(String email);

  Optional<User> findByEmail(String email);
}
