/**
 * Top-level abstract class of the hierarchy.
 * Demonstrates: abstract class, constructor, abstract method,
 * final methods, protected fields and an overridden Object.toString().
 */
abstract class Vehicle {
    protected String registrationNo;
    protected String brand;
    protected double baseRatePerDay;
    private boolean available = true;

    Vehicle(String registrationNo, String brand, double baseRatePerDay) {
        if (baseRatePerDay <= 0) {
            throw new IllegalArgumentException("Base rate per day must be positive.");
        }
        this.registrationNo = registrationNo;
        this.brand = brand;
        this.baseRatePerDay = baseRatePerDay;
        System.out.println("1. Vehicle constructor called for: " + brand + " (" + registrationNo + ")");
    }

    // Abstract method: must be implemented by every concrete vehicle type
    public abstract double calculateRent(int days);

    // final methods: cannot be overridden in subclasses
    final void displayRegistration() {
        System.out.println(brand + " has registration number " + registrationNo + ".");
    }

    final boolean isAvailable() {
        return available;
    }

    final void markRented() {
        available = false;
    }

    final void markReturned() {
        available = true;
    }

    final void validateDays(int days) {
        if (days <= 0) {
            throw new IllegalArgumentException("Number of rental days must be at least 1.");
        }
    }

    // Overriding a method from java.lang.Object
    @Override
    public String toString() {
        return "Vehicle[reg=" + registrationNo + ", brand=" + brand
                + ", rate/day=Rs." + baseRatePerDay
                + ", available=" + available + "]";
    }
}
