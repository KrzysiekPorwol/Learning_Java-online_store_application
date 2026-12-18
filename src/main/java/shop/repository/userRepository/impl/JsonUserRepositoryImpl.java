package shop.repository.userRepository.impl;

import shop.domain.user.User;
import shop.exception.PersistenceException;
import shop.mapper.UserMapper;
import shop.repository.json.UserJson;
import shop.repository.userRepository.UserRepository;
import tools.jackson.core.JacksonException;
import tools.jackson.core.exc.JacksonIOException;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.json.JsonMapper;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

public class JsonUserRepositoryImpl implements UserRepository {

  private final Map<String, User> users = new ConcurrentHashMap<>();
  private final Path path;
  private final JsonMapper jsonMapper;

  public JsonUserRepositoryImpl(Path path, JsonMapper jsonMapper) {
    this.path = path;
    this.jsonMapper = jsonMapper;
    readFromFile();
  }

  @Override
  public synchronized void save(User user) {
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
    } catch (IOException e) {
      throw PersistenceException.createDir();
    }
    List<UserJson> userJsons = users.values().stream().map(UserMapper::toJson).toList();
    try {
      jsonMapper.writeValue(path, userJsons);
    } catch (JacksonIOException e) {
      throw PersistenceException.writeFile("users");
    }
  }

  private void readFromFile() {
    if (Files.notExists(path)) {
      return;
    }
    List<UserJson> userJsons;
    try {
      userJsons = jsonMapper.readValue(path, new TypeReference<>() {});
    } catch (JacksonException e) {
      throw PersistenceException.readFile("users");
    }
    List<User> usersFromJson = userJsons.stream().map(UserMapper::fromJson).toList();
    usersFromJson.forEach(user -> users.put(user.getEmail(), user));
  }
}
