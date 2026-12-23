package shop.dto;

public record CreateUserCommand(
    String name,
    String email,
    AddressDto addressDto
) {
}
