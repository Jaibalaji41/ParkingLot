/**
 * Car.java
 * 
 * Concrete subclass of Vehicle representing a Car.
 * Demonstrates: Inheritance & Polymorphism
 * 
 * - Inheritance: Extends Vehicle, reusing licenseNumber and type fields.
 * - Polymorphism: A Car object can be referenced as a Vehicle,
 *   enabling uniform handling across different vehicle types.
 */
public class Car extends Vehicle {

    /**
     * Constructs a Car with the given license number.
     * The vehicle type is automatically set to "CAR".
     *
     * @param licenseNumber the car's license plate number
     */
    public Car(String licenseNumber) {
        super(licenseNumber, "CAR");
    }
}
