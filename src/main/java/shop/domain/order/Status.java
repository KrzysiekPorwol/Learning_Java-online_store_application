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
}
