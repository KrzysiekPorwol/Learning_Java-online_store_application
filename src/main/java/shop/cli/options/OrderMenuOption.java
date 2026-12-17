package shop.cli.options;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.util.Optional;

@RequiredArgsConstructor
@Getter
public enum OrderMenuOption {
  PLACE_ORDER(1, "Place order"),
  SHOW_MY_ORDERS(2, "Show my orders"),
  BACK(0, "Go back");

  private final int number;
  private final String description;

  public static Optional<OrderMenuOption> fromNumber(int number) {
    for (OrderMenuOption m : values()) {
      if (number == m.getNumber()) {
        return Optional.of(m);
      }
    }
    return Optional.empty();
  }
}
