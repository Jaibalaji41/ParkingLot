/**
 * ParkingSpot.java
 * 
 * Represents an individual parking spot within a parking floor.
 * Demonstrates: Encapsulation & Composition
 * 
 * - Encapsulation: Internal state (isOccupied) is managed through
 *   controlled methods park() and leave().
 * - Composition: ParkingSpot is a component of ParkingFloor —
 *   a floor "has" many spots (HAS-A relationship).
 */
public class ParkingSpot {

    // Private fields — encapsulation
    private String id;
    private boolean isOccupied;
    private String type;           // "CAR", "BIKE", or "TRUCK"
    private Vehicle parkedVehicle; // Reference to the vehicle currently parked

    /**
     * Constructs a ParkingSpot with the given ID and type.
     * Initially, the spot is unoccupied.
     *
     * @param id   unique identifier for this spot (e.g., "F1-S01")
     * @param type the type of vehicle this spot accommodates
     */
    public ParkingSpot(String id, String type) {
        this.id = id;
        this.type = type;
        this.isOccupied = false;
        this.parkedVehicle = null;
    }

    // ──────────────── Core Behaviours ────────────────

    /**
     * Parks a vehicle in this spot.
     *
     * @param vehicle the vehicle to park
     * @throws IllegalStateException if the spot is already occupied
     * @throws IllegalArgumentException if the vehicle type doesn't match the spot type
     */
    public void park(Vehicle vehicle) {
        if (isOccupied) {
            throw new IllegalStateException("Spot " + id + " is already occupied!");
        }
        if (!type.equalsIgnoreCase(vehicle.getType())) {
            throw new IllegalArgumentException(
                "Cannot park " + vehicle.getType() + " in a " + type + " spot!");
        }
        this.parkedVehicle = vehicle;
        this.isOccupied = true;
        System.out.println("  ✔ Vehicle " + vehicle + " parked at spot " + id);
    }

    /**
     * Removes the vehicle from this spot, freeing it for future use.
     *
     * @throws IllegalStateException if the spot is already empty
     */
    public void leave() {
        if (!isOccupied) {
            throw new IllegalStateException("Spot " + id + " is already empty!");
        }
        System.out.println("  ✔ Vehicle " + parkedVehicle + " left spot " + id);
        this.parkedVehicle = null;
        this.isOccupied = false;
    }

    // ──────────────── Getters ────────────────

    public String getId() {
        return id;
    }

    public boolean isOccupied() {
        return isOccupied;
    }

    public String getType() {
        return type;
    }

    public Vehicle getParkedVehicle() {
        return parkedVehicle;
    }

    @Override
    public String toString() {
        return "Spot{" + id + ", type=" + type + ", occupied=" + isOccupied + "}";
    }
}
