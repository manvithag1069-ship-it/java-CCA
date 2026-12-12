/**
 * Interface 1: anything that can be rented out.
 * Contains an abstract method and a default method.
 */
interface Rentable {
    void rent(String customerName, int days);

    default void printConfirmation(String customerName, double totalAmount) {
        System.out.println("Rental confirmed for " + customerName
                + ". Total payable: Rs." + totalAmount);
    }
}
