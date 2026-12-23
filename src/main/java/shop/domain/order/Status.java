package shop.domain.order;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Getter
public enum Status {
  NEW("Order awaiting fulfillment."),
  PROCESSING("The order is being processed."),
  COMPLETED("Order fulfilled."),
  FAILED("Order rejected.");

  private final String description;

  public boolean canMoveTo(Status next) {
    return switch (this) {
      case NEW -> next == PROCESSING;
      case PROCESSING -> next == COMPLETED || next == FAILED;
      case COMPLETED, FAILED -> false;
    };
  }
}
