package shop.repository.userRepository.impl;

import shop.domain.user.User;
import shop.mapper.UserMapper;
import shop.repository.json.UserJson;
import shop.repository.userRepository.UserRepository;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.json.JsonMapper;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class JsonUserRepositoryImpl implements UserRepository {

  private final Map<String, User> users = new HashMap<>();
  private final Path path;
  private final JsonMapper jsonMapper;

  public JsonUserRepositoryImpl(Path path, JsonMapper jsonMapper) {
    this.path = path;
    this.jsonMapper = jsonMapper;
    readFromFile();
  }


  @Override
  public void save(User user) {
    if (user == null) {
      throw new IllegalArgumentException("User cannot be null");
    }
    users.put(user.getEmail(), user);
    writeToFile();
  }

  @Override
  public boolean existsByEmail(String email) {
    return users.containsKey(email);
  }

  @Override
  public Optional<User> findByEmail(String email) {
    return Optional.ofNullable(users.get(email));
  }

  private void writeToFile() {
    try {
      Files.createDirectories(path.getParent());
//      narazie lapanie wyjatku na pałe zeby działało
    } catch (IOException e) {
      throw new UncheckedIOException(e);
    }
    List<UserJson> userJsons = users.values().stream().map(UserMapper::toJson).toList();
    jsonMapper.writeValue(path, userJsons);
  }

  private void readFromFile() {
    if (Files.notExists(path)) {
      return;
    }
    List<UserJson> userJsons = jsonMapper.readValue(path, new TypeReference<>() {});
    List<User> usersFromJson = userJsons.stream().map(UserMapper::fromJson).toList();
    usersFromJson.forEach(user -> users.put(user.getEmail(), user));
  }
}
