package shop.repository.userRepository.impl;

import shop.domain.users.User;
import shop.repository.userRepository.UserRepository;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class InMemoryUserRepositoryImpl implements UserRepository {

  private final Map<String, User> users = new HashMap<>();

  @Override
  public void save(User user) {
    if (user == null) {
      throw new IllegalArgumentException("User cannot be null");
    }
      users.put(user.getEmail(), user);
  }

  @Override
  public boolean existsByEmail(String email) {
    return users.containsKey(email);
  }

  @Override
  public Optional<User> findByEmail(String email) {
    return Optional.ofNullable(users.get(email));
  }
}
