/**
 * Bike.java
 * 
 * Concrete subclass of Vehicle representing a Bike.
 * Demonstrates: Inheritance & Polymorphism
 * 
 * - Inheritance: Extends Vehicle, reusing licenseNumber and type fields.
 * - Polymorphism: A Bike object can be referenced as a Vehicle,
 *   enabling uniform handling across different vehicle types.
 */
public class Bike extends Vehicle {

    /**
     * Constructs a Bike with the given license number.
     * The vehicle type is automatically set to "BIKE".
     *
     * @param licenseNumber the bike's license plate number
     */
    public Bike(String licenseNumber) {
        super(licenseNumber, "BIKE");
    }
}
