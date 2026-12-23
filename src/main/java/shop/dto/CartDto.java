package shop.dto;

import java.math.BigDecimal;
import java.util.List;

public record CartDto(
    List<CartItemDto> items,
    BigDecimal subtotal,
    BigDecimal discount,
    BigDecimal total
) {
}
