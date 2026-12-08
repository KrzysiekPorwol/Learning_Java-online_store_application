package shop.ui;

import lombok.RequiredArgsConstructor;
import shop.exception.InvalidInputException;

import java.util.Scanner;

@RequiredArgsConstructor
public class ConsoleReader {

  private final Scanner scanner;

  public int readUserInputMenu() {
    try {
      return Integer.parseInt(scanner.nextLine().trim());
    } catch (NumberFormatException e) {
      throw new InvalidInputException("This is not a number");
    }
  }
}
