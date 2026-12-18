package shop.mapper;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import shop.domain.user.Address;
import shop.domain.user.User;
import shop.dto.AddressDto;
import shop.dto.UserDto;
import shop.repository.json.AddressJson;
import shop.repository.json.UserJson;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public final class UserMapper {

  public static UserDto toDto(User user) {
    return new UserDto(
        user.getName(),
        user.getEmail(),
        new AddressDto(user.getAddress().getCity(), user.getAddress().getStreet()),
        user.getRole());
  }

  public static UserJson toJson(User user) {
    return new UserJson(
        user.getName(),
        user.getEmail(),
        new AddressJson(user.getAddress().getCity(), user.getAddress().getStreet()),
        user.getRole()
    );
  }

  public static User fromJson(UserJson userJson) {
    return User.of(
        userJson.name(),
        userJson.email(),
        userJson.address().city(),
        userJson.address().street(),
        userJson.role()
    );
  }

}
