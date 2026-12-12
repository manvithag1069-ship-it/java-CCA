/**
 * Interface 2: anything that carries insurance and is audited.
 * Declares rent(...) with the same signature as Rentable, so ONE
 * implementation in a class satisfies BOTH interfaces.
 */
interface Insurable {
    void rent(String customerName, int days); // Added here too

    default double calculateInsurance(int days) {
        return 100.0 * days;
    }

    default void logAudit(String detail) {
        System.out.println("[AUDIT] " + detail);
    }
}
