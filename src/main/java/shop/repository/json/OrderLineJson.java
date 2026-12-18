package shop.repository.json;

import java.math.BigDecimal;

public record OrderLineJson(
    Long productId,
    String productName,
    String configurationDescription,
    BigDecimal unitPrice,
    int quantity
) {
}
