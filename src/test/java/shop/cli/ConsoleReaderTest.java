package shop.cli;

import org.junit.jupiter.api.Test;
import shop.exception.InvalidInputException;

import java.math.BigDecimal;
import java.util.Scanner;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class ConsoleReaderTest {

  // Scanner czyta z tekstu zamiast z klawiatury
  private ConsoleReader readerWith(String input) {
    return new ConsoleReader(new Scanner(input));
  }

  @Test
  void shouldReadIntIgnoringSpaces() {
    ConsoleReader reader = readerWith(" 5 \n");

    int result = reader.readInt();

    assertThat(result).isEqualTo(5);
  }

  @Test
  void shouldThrowWhenIntIsNotANumber() {
    ConsoleReader reader = readerWith("abc\n");

    assertThatThrownBy(() -> reader.readInt())
        .isInstanceOf(InvalidInputException.class);
  }

  @Test
  void shouldReadBigDecimalWithDot() {
    ConsoleReader reader = readerWith("10.50\n");

    BigDecimal result = reader.readBigDecimal();

    assertThat(result).isEqualByComparingTo("10.50");
  }

  @Test
  void shouldReadBigDecimalWithComma() {
    ConsoleReader reader = readerWith("10,50\n");

    BigDecimal result = reader.readBigDecimal();

    assertThat(result).isEqualByComparingTo("10.50");
  }

  @Test
  void shouldThrowWhenBigDecimalIsNotANumber() {
    ConsoleReader reader = readerWith("abc\n");

    assertThatThrownBy(() -> reader.readBigDecimal())
        .isInstanceOf(InvalidInputException.class)
        .hasMessage("Invalid input: This is not a number");
  }

  @Test
  void shouldTrimString() {
    ConsoleReader reader = readerWith("  Dell XPS  \n");

    String result = reader.readString();

    assertThat(result).isEqualTo("Dell XPS");
  }
}
