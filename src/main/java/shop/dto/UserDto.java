package shop.dto;

import shop.domain.users.Role;

public record UserDto(
    String name,
    String email,
    AddressDto addressDto,
    Role role
) {
}
