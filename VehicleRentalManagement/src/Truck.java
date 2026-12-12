/** Concrete class: Truck -> MotorVehicle -> Vehicle; implements two interfaces. */
class Truck extends MotorVehicle implements Rentable, Insurable {
    private double loadCapacityTons;

    Truck(String registrationNo, String brand, double baseRatePerDay, String fuelType, double loadCapacityTons) {
        super(registrationNo, brand, baseRatePerDay, fuelType);
        this.loadCapacityTons = loadCapacityTons;
        System.out.println("3. Truck constructor called.");
    }

    // Base rate plus a load surcharge of Rs.200 per ton per day
    @Override
    public double calculateRent(int days) {
        validateDays(days);
        return (baseRatePerDay + loadCapacityTons * 200.0) * days;
    }

    // Overriding a default method of Insurable: commercial vehicles cost more to insure
    @Override
    public double calculateInsurance(int days) {
        return 300.0 * days;
    }

    // One single method satisfies BOTH Rentable.rent and Insurable.rent
    @Override
    public void rent(String customerName, int days) {
        if (!isAvailable()) {
            System.out.println(brand + " (" + registrationNo + ") is not available for rent.");
            return;
        }
        double rent = calculateRent(days);
        double insurance = calculateInsurance(days);
        markRented();
        System.out.println(customerName + " rented " + loadCapacityTons + "-ton truck " + brand
                + " for " + days + " day(s). Rent: Rs." + rent + ", Insurance: Rs." + insurance);
        logAudit("Truck rental " + registrationNo + " by " + customerName);
        printConfirmation(customerName, rent + insurance);
    }
}
