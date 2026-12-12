/**
 * Second-level abstract class (does not implement calculateRent, so it stays abstract).
 * Demonstrates multilevel inheritance and constructor chaining via super(...).
 */
abstract class MotorVehicle extends Vehicle {
    protected String fuelType;

    MotorVehicle(String registrationNo, String brand, double baseRatePerDay, String fuelType) {
        super(registrationNo, brand, baseRatePerDay); // Calls Vehicle constructor
        this.fuelType = fuelType;
        System.out.println("2. MotorVehicle constructor called.");
    }

    void refuel() {
        System.out.println(brand + " refuelled with " + fuelType + ".");
    }
}
