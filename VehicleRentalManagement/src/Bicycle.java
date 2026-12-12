/** Concrete class: Bicycle -> Vehicle directly (not a motor vehicle); implements Rentable. */
class Bicycle extends Vehicle implements Rentable {
    private int gears;

    Bicycle(String registrationNo, String brand, double baseRatePerDay, int gears) {
        super(registrationNo, brand, baseRatePerDay); // Calls Vehicle constructor
        this.gears = gears;
        System.out.println("2. Bicycle constructor called.");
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
        System.out.println(customerName + " rented " + gears + "-gear bicycle " + brand
                + " for " + days + " day(s). Rent: Rs." + rent);
        printConfirmation(customerName, rent);
    }
}
