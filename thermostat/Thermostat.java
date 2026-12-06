package thermostat;

public class Thermostat {
    private double temperature;

    public Thermostat(double initialTemp) {
        if (initialTemp >= 10.0 && initialTemp <= 30.0) {
            temperature = initialTemp;
        } else {
            temperature = 20.0; // Default safe fallback
        }
    }

    public double getTemperature() {
        return temperature;
    }

    public void setTemperature(double newTemp) {
        if (newTemp >= 10.0 && newTemp <= 30.0) {
            temperature = newTemp;
        } else {
            System.out.println("Error: Temperature must be between 10 and 30.");
        }
    }
}

class Driver {
    public static void main(String[] args) {
        Thermostat loungeThermostat = new Thermostat(21.5);
        System.out.println("Initial temperature: " + loungeThermostat.getTemperature());

        // Attempt to set an invalid temperature
        loungeThermostat.setTemperature(45.0);

        // Verify protection (should still be 21.5)
        System.out.println("Current temperature: " + loungeThermostat.getTemperature());
    }
}
