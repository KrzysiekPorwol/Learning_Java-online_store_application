package shop.domain.product.option.impl;

import shop.domain.product.option.Color;
import shop.domain.product.option.Cpu;
import shop.domain.product.option.ProductConfiguration;
import shop.domain.product.option.Ram;

import java.math.BigDecimal;

public record
LaptopConfiguration(Cpu cpu, Ram ram, Color color) implements ProductConfiguration {

    @Override
    public BigDecimal surcharge() {
      return cpu.getSurcharge().add(ram.getSurcharge().add(color.getSurcharge()));
    }

    @Override
    public String description() {
      return "Configuration: CPU - " + cpu.getLabel() + " | RAM - " + ram.getLabel() + " | Color - " + color.getLabel();
    }
}
