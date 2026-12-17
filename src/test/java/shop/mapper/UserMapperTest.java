package shop.mapper;

import org.junit.jupiter.api.Test;
import shop.domain.user.Role;
import shop.domain.user.User;
import shop.dto.UserDto;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertAll;

class UserMapperTest {

  private final User user = User.of("Krzysztof Ibisz", "krzysztof@x.pl", "Radlin", "Sosnowa");

  @Test
  void shouldMapAllFields() {
    UserDto dto = UserMapper.toDto(user);

    assertAll(
        () -> assertThat(dto.name()).isEqualTo("Krzysztof Ibisz"),
        () -> assertThat(dto.email()).isEqualTo("krzysztof@x.pl"),
        () -> assertThat(dto.addressDto().city()).isEqualTo("Radlin"),
        () -> assertThat(dto.addressDto().street()).isEqualTo("Sosnowa"),
        () -> assertThat(dto.role()).isEqualTo(Role.CUSTOMER)
    );
  }
}
