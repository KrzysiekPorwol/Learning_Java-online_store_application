package shop.repository.json;

import shop.domain.user.Role;

public record UserJson (
    String name,
    String email,
    AddressJson address,
    Role role
) {
}
