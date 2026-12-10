package shop.ui;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import shop.domain.products.ProductType;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public final class ConsolePrinter {

  static void printProductTypes() {
    for (ProductType m : ProductType.values()) {
      System.out.println(m.getNumber() + " | " + m.getDescription());
    }
  }
}
