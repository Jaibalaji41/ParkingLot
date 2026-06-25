import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.UUID;

/**
 * Ticket.java
 * 
 * Represents a parking ticket issued when a vehicle enters the lot.
 * Demonstrates: Encapsulation & Composition
 * 
 * - Encapsulation: Ticket details are private; only read access is provided.
 * - Composition: A Ticket "has" a ParkingSpot reference (HAS-A relationship).
 *   The ticket is linked to a specific spot for the duration of the stay.
 */
public class Ticket {

    private String ticketId;
    private LocalDateTime entryTime;
    private ParkingSpot spot;   // Composition — ticket references a spot

    // Formatter for readable date-time output
    private static final DateTimeFormatter FORMATTER =
            DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");

    /**
     * Constructs a Ticket for the given parking spot.
     * The ticket ID is auto-generated and the entry time is set to now.
     *
     * @param spot the ParkingSpot assigned to this ticket
     */
    public Ticket(ParkingSpot spot) {
        // Generate a short unique ticket ID (first 8 chars of UUID)
        this.ticketId = "TKT-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        this.entryTime = LocalDateTime.now();
        this.spot = spot;
    }

    // ──────────────── Duration Calculation ────────────────

    /**
     * Calculates the parking duration in minutes from entry time until now.
     *
     * @return duration in minutes
     */
    public long getDurationMinutes() {
        return ChronoUnit.MINUTES.between(entryTime, LocalDateTime.now());
    }

    // ──────────────── Getters ────────────────

    public String getTicketId() {
        return ticketId;
    }

    public LocalDateTime getEntryTime() {
        return entryTime;
    }

    public String getFormattedEntryTime() {
        return entryTime.format(FORMATTER);
    }

    public ParkingSpot getSpot() {
        return spot;
    }

    @Override
    public String toString() {
        return "Ticket{" + ticketId
                + ", entry=" + getFormattedEntryTime()
                + ", spot=" + spot.getId() + "}";
    }
}
