package shop.domain.order;

import java.time.Instant;
import java.util.UUID;

public record Invoice(UUID id, Instant dateOfIssue) {

}
