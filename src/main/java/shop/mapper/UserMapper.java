package shop.mapper;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import shop.domain.products.Product;
import shop.domain.users.User;
import shop.dto.AddressDto;
import shop.dto.ProductDto;
import shop.dto.UserDto;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public final class UserMapper {

  public static UserDto toDto(User user) {
    return new UserDto(
        user.getName(),
        user.getEmail(),
        new AddressDto(user.getAddress().getCity(), user.getAddress().getStreet()),
        user.getRole());
  }

}
