package com.randa.structuralpatterns.adapter;

/**
 * Adapter converts the incompatible Fahrenheit sensor interface into the
 * Celsius interface expected by the application.
 */
public final class AdapterDemo {

    private AdapterDemo() {
    }

    /** Target interface used by the modern application. */
    private interface TemperatureService {
        double getTemperatureCelsius();
    }

    /** Existing class with an incompatible interface. */
    private static final class LegacyFahrenheitSensor {
        private final double temperatureFahrenheit;

        private LegacyFahrenheitSensor(double temperatureFahrenheit) {
            this.temperatureFahrenheit = temperatureFahrenheit;
        }

        private double readFahrenheit() {
            return temperatureFahrenheit;
        }
    }

    /** Adapter delegates to the legacy object and converts its result. */
    private static final class FahrenheitToCelsiusAdapter implements TemperatureService {
        private final LegacyFahrenheitSensor sensor;

        private FahrenheitToCelsiusAdapter(LegacyFahrenheitSensor sensor) {
            this.sensor = sensor;
        }

        @Override
        public double getTemperatureCelsius() {
            return (sensor.readFahrenheit() - 32.0) * 5.0 / 9.0;
        }
    }

    public static void run() {
        LegacyFahrenheitSensor oldSensor = new LegacyFahrenheitSensor(77.0);
        TemperatureService service = new FahrenheitToCelsiusAdapter(oldSensor);

        System.out.printf("Legacy sensor: %.1f F%n", oldSensor.readFahrenheit());
        System.out.printf("Application receives: %.1f C%n", service.getTemperatureCelsius());
        System.out.println("Result: incompatible interfaces now collaborate through the adapter.");
    }
}

