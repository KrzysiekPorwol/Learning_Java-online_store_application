package shop.domain.config.impl;

import shop.domain.config.Color;
import shop.domain.config.Cpu;
import shop.domain.config.ProductConfiguration;
import shop.domain.config.Ram;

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
