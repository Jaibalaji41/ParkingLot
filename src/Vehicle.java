/**
 * Vehicle.java
 * 
 * Abstract base class representing a generic vehicle.
 * Demonstrates: Abstraction & Encapsulation
 * 
 * - Abstraction: Cannot instantiate Vehicle directly; concrete subclasses
 *   (Car, Bike, Truck) must be used instead.
 * - Encapsulation: Fields are private, accessed only through getters.
 */
public abstract class Vehicle {

    // Private fields — encapsulation hides internal state
    private String licenseNumber;
    private String type;

    /**
     * Constructs a Vehicle with the given license number and type.
     *
     * @param licenseNumber the vehicle's license plate number
     * @param type          the type of vehicle (CAR, BIKE, TRUCK)
     */
    public Vehicle(String licenseNumber, String type) {
        this.licenseNumber = licenseNumber;
        this.type = type;
    }

    // ──────────────── Getters (Encapsulation) ────────────────

    public String getLicenseNumber() {
        return licenseNumber;
    }

    public String getType() {
        return type;
    }

    // ──────────────── Overridden toString ────────────────

    @Override
    public String toString() {
        return type + " [" + licenseNumber + "]";
    }
}
