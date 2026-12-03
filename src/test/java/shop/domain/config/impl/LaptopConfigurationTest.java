package shop.domain.config.impl;

import org.junit.jupiter.api.Test;
import shop.domain.config.Color;
import shop.domain.config.Cpu;
import shop.domain.config.Ram;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;

class LaptopConfigurationTest {

  @Test
  void shouldSumSurcharges() {
    LaptopConfiguration laptopConfiguration = new LaptopConfiguration(Cpu.I7, Ram.GB_16, Color.BLACK);

    BigDecimal additionalPayment = laptopConfiguration.surcharge();

    assertThat(additionalPayment).isEqualByComparingTo(new BigDecimal("1300"));
  }
}