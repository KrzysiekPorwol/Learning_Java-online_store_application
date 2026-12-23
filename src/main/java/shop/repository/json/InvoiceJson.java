package shop.repository.json;

import java.time.Instant;
import java.util.UUID;

public record InvoiceJson(UUID id, Instant dateOfIssue) {
}
