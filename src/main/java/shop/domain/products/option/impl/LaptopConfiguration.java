package shop.domain.products.option.impl;

import shop.domain.products.option.Color;
import shop.domain.products.option.Cpu;
import shop.domain.products.option.ProductConfiguration;
import shop.domain.products.option.Ram;

import java.math.BigDecimal;

public record LaptopConfiguration(Cpu cpu, Ram ram, Color color) implements ProductConfiguration {

    @Override
    public BigDecimal surcharge() {
      return cpu.getSurcharge().add(ram.getSurcharge().add(color.getSurcharge()));
    }

    @Override
    public String description() {
      return "Configuration: CPU - " + cpu.getLabel() + " | RAM - " + ram.getLabel() + " | Color - " + color.getLabel();
    }
}
