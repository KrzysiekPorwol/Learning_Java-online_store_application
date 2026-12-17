package shop.repository.json;

import shop.domain.user.Role;

public record UserJson (
    String name,
    String email,
    String city,
    String street,
    Role role
) {
}
