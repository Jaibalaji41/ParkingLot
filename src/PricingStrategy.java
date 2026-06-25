/**
 * PricingStrategy.java
 * 
 * Interface defining the contract for parking fee calculation.
 * Demonstrates: Abstraction & Polymorphism (Strategy Design Pattern)
 * 
 * - Abstraction: Defines WHAT must be done (calculate a fee) without
 *   specifying HOW. Concrete classes provide the implementation.
 * - Polymorphism: Any class implementing this interface can be used
 *   interchangeably wherever a PricingStrategy is expected, allowing
 *   the parking lot to switch pricing models at runtime.
 */
public interface PricingStrategy {

    /**
     * Calculates the parking fee based on the duration.
     *
     * @param durationHours the number of hours parked (minimum 1)
     * @return the calculated fee in ₹ (Indian Rupees)
     */
    double calculate(double durationHours);
}
