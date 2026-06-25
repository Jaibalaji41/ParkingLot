/**
 * Truck.java
 * 
 * Concrete subclass of Vehicle representing a Truck.
 * Demonstrates: Inheritance & Polymorphism
 * 
 * - Inheritance: Extends Vehicle, reusing licenseNumber and type fields.
 * - Polymorphism: A Truck object can be referenced as a Vehicle,
 *   enabling uniform handling across different vehicle types.
 */
public class Truck extends Vehicle {

    /**
     * Constructs a Truck with the given license number.
     * The vehicle type is automatically set to "TRUCK".
     *
     * @param licenseNumber the truck's license plate number
     */
    public Truck(String licenseNumber) {
        super(licenseNumber, "TRUCK");
    }
}
