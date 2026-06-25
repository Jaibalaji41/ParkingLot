import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * ParkingLot.java
 * 
 * Top-level class representing the entire parking lot facility.
 * Demonstrates: Composition, Encapsulation, and Polymorphism
 * 
 * - Composition: A ParkingLot "has" multiple ParkingFloor objects.
 * - Encapsulation: Internal floors and active tickets are private.
 * - Polymorphism: The parkVehicle() method accepts any Vehicle subclass
 *   (Car, Bike, or Truck) through the Vehicle reference.
 */
public class ParkingLot {

    private String name;
    private List<ParkingFloor> floors;          // Composition — lot owns floors
    private Map<String, Ticket> activeTickets;  // Maps ticketId → Ticket

    /**
     * Constructs a ParkingLot with the given name.
     *
     * @param name the name of the parking lot
     */
    public ParkingLot(String name) {
        this.name = name;
        this.floors = new ArrayList<>();
        this.activeTickets = new HashMap<>();
    }

    // ──────────────── Floor Management ────────────────

    /**
     * Adds a new floor to the parking lot.
     *
     * @param floor the ParkingFloor to add
     */
    public void addFloor(ParkingFloor floor) {
        floors.add(floor);
        System.out.println("  ✔ Added " + floor.getId() + " to " + name);
    }

    // ──────────────── Spot Search ────────────────

    /**
     * Searches all floors for the first available parking spot
     * matching the given vehicle type.
     *
     * @param vehicleType the type of vehicle
     * @return the first available ParkingSpot, or null if full
     */
    public ParkingSpot findSpot(String vehicleType) {
        for (ParkingFloor floor : floors) {
            ParkingSpot spot = floor.getAvailableSpot(vehicleType);
            if (spot != null) {
                System.out.println("  ℹ Found available spot " + spot.getId()
                        + " on " + floor.getId());
                return spot;
            }
        }
        return null; // Parking lot is full for this vehicle type
    }

    // ──────────────── Vehicle Entry ────────────────

    /**
     * Parks a vehicle in the lot:
     * 1. Finds an available spot matching the vehicle type.
     * 2. Parks the vehicle in the spot.
     * 3. Generates and returns a Ticket.
     *
     * Demonstrates Polymorphism — accepts any Vehicle subclass.
     *
     * @param vehicle the Vehicle to park (Car, Bike, or Truck)
     * @return the generated Ticket, or null if no spot is available
     */
    public Ticket parkVehicle(Vehicle vehicle) {
        System.out.println("\n► ENTRY: " + vehicle);
        ParkingSpot spot = findSpot(vehicle.getType());

        if (spot == null) {
            System.out.println("  ✖ Sorry, no available " + vehicle.getType()
                    + " spots in " + name + "!");
            return null;
        }

        // Park the vehicle
        spot.park(vehicle);

        // Generate a ticket
        Ticket ticket = new Ticket(spot);
        activeTickets.put(ticket.getTicketId(), ticket);

        System.out.println("  🎫 Ticket generated: " + ticket.getTicketId());
        return ticket;
    }

    // ──────────────── Vehicle Exit ────────────────

    /**
     * Processes a vehicle exit:
     * 1. Retrieves the ticket.
     * 2. Calculates parking duration.
     * 3. Calculates the fee using the provided PricingStrategy.
     * 4. Frees the parking spot.
     *
     * Demonstrates Polymorphism through the PricingStrategy interface —
     * any pricing strategy implementation can be passed in.
     *
     * @param ticketId the ID of the ticket to process
     * @param strategy the PricingStrategy to use for fee calculation
     * @return the calculated parking fee, or -1 if ticket not found
     */
    public double processExit(String ticketId, PricingStrategy strategy) {
        System.out.println("\n◄ EXIT: Ticket " + ticketId);

        Ticket ticket = activeTickets.get(ticketId);

        if (ticket == null) {
            System.out.println("  ✖ Invalid ticket ID: " + ticketId);
            return -1;
        }

        // Calculate duration in hours
        long durationMinutes = ticket.getDurationMinutes();
        double durationHours = Math.max(1, Math.ceil(durationMinutes / 60.0));

        System.out.println("  ℹ Duration: " + durationMinutes + " minutes ("
                + (int) durationHours + " hour(s))");

        // Calculate fee using strategy pattern (polymorphism)
        double fee = strategy.calculate(durationHours);
        System.out.println("  💰 Parking fee: ₹" + String.format("%.2f", fee));

        // Free the spot
        ticket.getSpot().leave();

        // Remove ticket from active tickets
        activeTickets.remove(ticketId);

        return fee;
    }

    /**
     * Simulates a vehicle exit with a custom parking duration (for demo purposes).
     * This allows us to test with different durations without waiting in real-time.
     *
     * @param ticketId        the ID of the ticket to process
     * @param strategy        the PricingStrategy to use
     * @param simulatedHours  the number of hours to simulate
     * @return the calculated parking fee, or -1 if ticket not found
     */
    public double processExitSimulated(String ticketId, PricingStrategy strategy,
                                        double simulatedHours) {
        System.out.println("\n◄ EXIT: Ticket " + ticketId);

        Ticket ticket = activeTickets.get(ticketId);

        if (ticket == null) {
            System.out.println("  ✖ Invalid ticket ID: " + ticketId);
            return -1;
        }

        double hours = Math.max(1, simulatedHours);
        System.out.println("  ℹ Simulated duration: " + (int) hours + " hour(s)");

        // Calculate fee using strategy pattern (polymorphism)
        double fee = strategy.calculate(hours);
        System.out.println("  💰 Parking fee: ₹" + String.format("%.2f", fee));

        // Free the spot
        ticket.getSpot().leave();

        // Remove ticket from active tickets
        activeTickets.remove(ticketId);

        return fee;
    }

    // ──────────────── Display Status ────────────────

    /**
     * Prints a summary of the parking lot's current status.
     */
    public void displayStatus() {
        System.out.println("\n═════════════════════════════════════════════");
        System.out.println("  🅿  PARKING LOT STATUS: " + name);
        System.out.println("═════════════════════════════════════════════");

        for (ParkingFloor floor : floors) {
            System.out.println("\n  📁 " + floor.getId());
            System.out.println("    CAR spots available  : "
                    + floor.getAvailableSpotCount("CAR"));
            System.out.println("    BIKE spots available : "
                    + floor.getAvailableSpotCount("BIKE"));
            System.out.println("    TRUCK spots available: "
                    + floor.getAvailableSpotCount("TRUCK"));
        }

        System.out.println("\n  🎫 Active tickets: " + activeTickets.size());
        System.out.println("═════════════════════════════════════════════");
    }

    // ──────────────── Getters ────────────────

    public String getName() {
        return name;
    }

    public List<ParkingFloor> getFloors() {
        return floors;
    }
}
