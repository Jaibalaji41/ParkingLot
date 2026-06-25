import java.util.ArrayList;
import java.util.List;

/**
 * ParkingFloor.java
 * 
 * Represents a single floor within the parking lot, containing
 * multiple parking spots.
 * Demonstrates: Composition & Encapsulation
 * 
 * - Composition: A ParkingFloor "has" a list of ParkingSpot objects
 *   (HAS-A relationship). If the floor is removed, its spots go with it.
 * - Encapsulation: The internal list of spots is private; access is
 *   controlled through addSpot() and getAvailableSpot().
 */
public class ParkingFloor {

    private String id;
    private List<ParkingSpot> spots;  // Composition — floor owns its spots

    /**
     * Constructs a ParkingFloor with the given ID.
     *
     * @param id unique identifier for this floor (e.g., "Floor-1")
     */
    public ParkingFloor(String id) {
        this.id = id;
        this.spots = new ArrayList<>();
    }

    // ──────────────── Spot Management ────────────────

    /**
     * Adds a parking spot to this floor.
     *
     * @param spot the ParkingSpot to add
     */
    public void addSpot(ParkingSpot spot) {
        spots.add(spot);
    }

    /**
     * Searches for the first available (unoccupied) parking spot
     * that matches the requested vehicle type.
     *
     * @param vehicleType the type of vehicle ("CAR", "BIKE", "TRUCK")
     * @return the first available ParkingSpot, or null if none found
     */
    public ParkingSpot getAvailableSpot(String vehicleType) {
        for (ParkingSpot spot : spots) {
            if (!spot.isOccupied() && spot.getType().equalsIgnoreCase(vehicleType)) {
                return spot;
            }
        }
        return null; // No available spot on this floor
    }

    // ──────────────── Getters ────────────────

    public String getId() {
        return id;
    }

    public List<ParkingSpot> getSpots() {
        return spots;
    }

    /**
     * Returns the total number of available spots on this floor
     * for a given vehicle type.
     *
     * @param vehicleType the type of vehicle
     * @return count of available spots
     */
    public int getAvailableSpotCount(String vehicleType) {
        int count = 0;
        for (ParkingSpot spot : spots) {
            if (!spot.isOccupied() && spot.getType().equalsIgnoreCase(vehicleType)) {
                count++;
            }
        }
        return count;
    }

    @Override
    public String toString() {
        return "ParkingFloor{" + id + ", totalSpots=" + spots.size() + "}";
    }
}
