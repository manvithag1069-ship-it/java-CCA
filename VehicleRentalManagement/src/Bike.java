/** Concrete class: Bike -> MotorVehicle -> Vehicle; implements only Rentable. */
class Bike extends MotorVehicle implements Rentable {
    private int engineCc;

    Bike(String registrationNo, String brand, double baseRatePerDay, String fuelType, int engineCc) {
        super(registrationNo, brand, baseRatePerDay, fuelType);
        this.engineCc = engineCc;
        System.out.println("3. Bike constructor called.");
    }

    @Override
    public double calculateRent(int days) {
        validateDays(days);
        return baseRatePerDay * days;
    }

    @Override
    public void rent(String customerName, int days) {
        if (!isAvailable()) {
            System.out.println(brand + " (" + registrationNo + ") is not available for rent.");
            return;
        }
        double rent = calculateRent(days);
        markRented();
        System.out.println(customerName + " rented " + engineCc + "cc bike " + brand
                + " for " + days + " day(s). Rent: Rs." + rent);
        printConfirmation(customerName, rent);
    }

    // Overriding a default method of the interface
    @Override
    public void printConfirmation(String customerName, double totalAmount) {
        System.out.println("Bike rental confirmed for " + customerName
                + ". Total: Rs." + totalAmount + ". Free helmet included!");
    }
}
