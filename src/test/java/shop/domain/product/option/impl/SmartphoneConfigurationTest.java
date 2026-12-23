package shop.domain.product.option.impl;

import org.junit.jupiter.api.Test;
import shop.domain.product.option.Accessory;
import shop.domain.product.option.BatteryCapacity;
import shop.domain.product.option.Color;

import java.math.BigDecimal;
import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertEquals;

class SmartphoneConfigurationTest {

  @Test
  void shouldSumSurchargesWithAccessories() {
    SmartphoneConfiguration smartphoneConfiguration = new SmartphoneConfiguration(Color.BLACK, BatteryCapacity.BIG, Set.of(Accessory.CHARGER, Accessory.CASE));

    BigDecimal additionalPayment = smartphoneConfiguration.surcharge();

    assertThat(additionalPayment).isEqualByComparingTo(new BigDecimal("648"));
  }

  @Test
  void shouldSumSurchargesWithoutAccessories() {
    SmartphoneConfiguration smartphoneConfiguration = new SmartphoneConfiguration(Color.BLACK, BatteryCapacity.BIG, Set.of());

    BigDecimal additionalPayment = smartphoneConfiguration.surcharge();

    assertThat(additionalPayment).isEqualByComparingTo(new BigDecimal("500"));
  }

  @Test
  void shouldCompareTwoIdenticalConfigurations() {
    SmartphoneConfiguration smartphoneConfiguration = new SmartphoneConfiguration(Color.BLACK, BatteryCapacity.BIG, Set.of(Accessory.CHARGER, Accessory.CASE));
    SmartphoneConfiguration smartphoneConfiguration2 = new SmartphoneConfiguration(Color.BLACK, BatteryCapacity.BIG, Set.of(Accessory.CASE, Accessory.CHARGER));

    assertEquals(smartphoneConfiguration, smartphoneConfiguration2);
  }
}
