/**
 * HourlyPricingStrategy.java
 * 
 * Concrete implementation of PricingStrategy that charges
 * a fixed rate per hour.
 * Demonstrates: Polymorphism (implementing an interface)
 * 
 * - Polymorphism: This class can be substituted wherever a
 *   PricingStrategy reference is used, enabling the parking lot
 *   to change its pricing model without modifying existing code
 *   (Open-Closed Principle).
 * 
 * Rate Card (per hour):
 *   - Default rate: ₹30/hour (can be customised via constructor)
 */
public class HourlyPricingStrategy implements PricingStrategy {

    private double ratePerHour;

    /**
     * Constructs an HourlyPricingStrategy with a custom rate.
     *
     * @param ratePerHour the charge per hour in ₹
     */
    public HourlyPricingStrategy(double ratePerHour) {
        if (ratePerHour <= 0) {
            throw new IllegalArgumentException("Rate per hour must be positive!");
        }
        this.ratePerHour = ratePerHour;
    }

    /**
     * Constructs an HourlyPricingStrategy with the default rate of ₹30/hour.
     */
    public HourlyPricingStrategy() {
        this(30.0); // Default: ₹30 per hour
    }

    /**
     * Calculates the parking fee as: rate × hours.
     *
     * @param durationHours number of hours parked
     * @return total fee in ₹
     */
    @Override
    public double calculate(double durationHours) {
        return ratePerHour * durationHours;
    }

    @Override
    public String toString() {
        return "HourlyPricing @ ₹" + String.format("%.2f", ratePerHour) + "/hour";
    }
}
