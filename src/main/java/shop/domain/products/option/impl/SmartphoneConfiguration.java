package shop.domain.products.option.impl;

import shop.domain.products.option.Accessory;
import shop.domain.products.option.BatteryCapacity;
import shop.domain.products.option.Color;
import shop.domain.products.option.ProductConfiguration;

import java.math.BigDecimal;
import java.util.Set;
import java.util.stream.Collectors;

public record SmartphoneConfiguration(Color color, BatteryCapacity battery, Set<Accessory> accessories)
    implements ProductConfiguration {

  public SmartphoneConfiguration {
    accessories = Set.copyOf(accessories);
  }

  @Override
  public BigDecimal surcharge() {
    BigDecimal accessoriesSurcharge = accessories.stream()
        .map(Accessory::getSurcharge)
        .reduce(BigDecimal.ZERO, BigDecimal::add);

    return color.getSurcharge().add(battery.getSurcharge()).add(accessoriesSurcharge);
  }

  @Override
  public String description() {
    return "Configuration: Color - " + color.getLabel()
        + " | Battery - " + battery.getLabel()
        + " | Accessories - " + accessoriesDescription();
  }

  private String accessoriesDescription() {
    if (accessories.isEmpty()) {
      return "none";
    }
    return accessories.stream()
        .sorted()
        .map(Accessory::getLabel)
        .collect(Collectors.joining(", "));
  }
}
