package shop.ui;

import lombok.RequiredArgsConstructor;
import shop.exception.InvalidInputException;

import java.math.BigDecimal;
import java.util.Scanner;

@RequiredArgsConstructor
public class ConsoleReader {

  private final Scanner scanner;

  public int readInt() {
    try {
      return Integer.parseInt(scanner.nextLine().trim());
    } catch (NumberFormatException e) {
      throw new InvalidInputException("This is not a number");
    }
  }

  public BigDecimal readBigDecimal() {
    try {
      String input = scanner.nextLine().trim().replace(',', '.');
      return new BigDecimal(input);
    } catch (NumberFormatException e) {
      throw new InvalidInputException("This is not a number");
    }
  }

  public String readString() {
    return scanner.nextLine().trim();
  }
}
