package shop.dto;

import shop.domain.user.Role;

public record UserDto(
    String name,
    String email,
    AddressDto addressDto,
    Role role
) {
}
