package com.test.pattern.structural;

/** Converts a legacy Fahrenheit thermometer to the application's Celsius interface. */
public final class AdapterPattern {
  private AdapterPattern() {}
  public interface CelsiusSensor { double temperatureCelsius(); }
  public interface FahrenheitThermometer { double temperatureFahrenheit(); }

  public static final class ThermometerAdapter implements CelsiusSensor {
    private final FahrenheitThermometer thermometer;
    public ThermometerAdapter(FahrenheitThermometer thermometer) {
      this.thermometer = java.util.Objects.requireNonNull(thermometer);
    }
    @Override public double temperatureCelsius() {
      return (thermometer.temperatureFahrenheit() - 32) * 5 / 9;
    }
  }
}
