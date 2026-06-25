/**
 * Main.java
 * 
 * Entry point for the Parking Lot Management System.
 * Demonstrates all OOP concepts working together:
 * 
 * 1. Abstraction    — Vehicle is abstract; PricingStrategy is an interface.
 * 2. Encapsulation  — All fields are private with controlled access.
 * 3. Inheritance    — Car, Bike, Truck extend Vehicle.
 * 4. Polymorphism   — Vehicles are handled uniformly; pricing is pluggable.
 * 5. Composition    — ParkingLot has Floors, Floors have Spots, Tickets have Spots.
 */
public class Main {

    public static void main(String[] args) {

        System.out.println("╔══════════════════════════════════════════════════╗");
        System.out.println("║    🅿  PARKING LOT MANAGEMENT SYSTEM  🅿         ║");
        System.out.println("║    ─── Object-Oriented Design in Java ───       ║");
        System.out.println("╚══════════════════════════════════════════════════╝");

        // ─────────────────────────────────────────────────
        // 1. CREATE THE PARKING LOT
        // ─────────────────────────────────────────────────
        System.out.println("\n▬▬▬ STEP 1: Setting up the Parking Lot ▬▬▬");

        ParkingLot lot = new ParkingLot("City Centre Parking");

        // Create Floor 1
        ParkingFloor floor1 = new ParkingFloor("Floor-1");
        floor1.addSpot(new ParkingSpot("F1-C01", "CAR"));
        floor1.addSpot(new ParkingSpot("F1-C02", "CAR"));
        floor1.addSpot(new ParkingSpot("F1-C03", "CAR"));
        floor1.addSpot(new ParkingSpot("F1-B01", "BIKE"));
        floor1.addSpot(new ParkingSpot("F1-B02", "BIKE"));
        floor1.addSpot(new ParkingSpot("F1-T01", "TRUCK"));

        // Create Floor 2
        ParkingFloor floor2 = new ParkingFloor("Floor-2");
        floor2.addSpot(new ParkingSpot("F2-C01", "CAR"));
        floor2.addSpot(new ParkingSpot("F2-C02", "CAR"));
        floor2.addSpot(new ParkingSpot("F2-B01", "BIKE"));
        floor2.addSpot(new ParkingSpot("F2-B02", "BIKE"));
        floor2.addSpot(new ParkingSpot("F2-T01", "TRUCK"));
        floor2.addSpot(new ParkingSpot("F2-T02", "TRUCK"));

        // Add floors to the lot
        lot.addFloor(floor1);
        lot.addFloor(floor2);

        // Display initial status
        lot.displayStatus();

        // ─────────────────────────────────────────────────
        // 2. VEHICLE ENTRY — Park various vehicles
        // ─────────────────────────────────────────────────
        System.out.println("\n▬▬▬ STEP 2: Vehicle Entry ▬▬▬");

        // Create vehicles (Polymorphism — all referenced as Vehicle)
        Vehicle car1   = new Car("KA-01-AB-1234");
        Vehicle car2   = new Car("MH-12-CD-5678");
        Vehicle bike1  = new Bike("KA-05-EF-9012");
        Vehicle bike2  = new Bike("TN-09-GH-3456");
        Vehicle truck1 = new Truck("AP-28-JK-7890");
        Vehicle truck2 = new Truck("KL-07-LM-1122");

        // Park them
        Ticket ticketCar1   = lot.parkVehicle(car1);
        Ticket ticketCar2   = lot.parkVehicle(car2);
        Ticket ticketBike1  = lot.parkVehicle(bike1);
        Ticket ticketBike2  = lot.parkVehicle(bike2);
        Ticket ticketTruck1 = lot.parkVehicle(truck1);
        Ticket ticketTruck2 = lot.parkVehicle(truck2);

        // Display status after entry
        lot.displayStatus();

        // ─────────────────────────────────────────────────
        // 3. DISPLAY TICKET DETAILS
        // ─────────────────────────────────────────────────
        System.out.println("\n▬▬▬ STEP 3: Ticket Details ▬▬▬");

        System.out.println("\n  🎫 " + ticketCar1);
        System.out.println("  🎫 " + ticketCar2);
        System.out.println("  🎫 " + ticketBike1);
        System.out.println("  🎫 " + ticketBike2);
        System.out.println("  🎫 " + ticketTruck1);
        System.out.println("  🎫 " + ticketTruck2);

        // ─────────────────────────────────────────────────
        // 4. VEHICLE EXIT — Calculate fees & free spots
        // ─────────────────────────────────────────────────
        System.out.println("\n▬▬▬ STEP 4: Vehicle Exit & Fee Calculation ▬▬▬");

        // Create pricing strategy (Strategy Pattern)
        PricingStrategy hourlyPricing = new HourlyPricingStrategy(30.0);
        System.out.println("  ℹ Pricing: " + hourlyPricing);

        // Simulate exits with different durations
        // (Using simulated hours since real-time would require waiting)
        lot.processExitSimulated(ticketCar1.getTicketId(), hourlyPricing, 3);   // 3 hours
        lot.processExitSimulated(ticketBike1.getTicketId(), hourlyPricing, 1);  // 1 hour
        lot.processExitSimulated(ticketTruck1.getTicketId(), hourlyPricing, 5); // 5 hours

        // Display status after some exits
        lot.displayStatus();

        // ─────────────────────────────────────────────────
        // 5. EDGE CASES & EXCEPTION HANDLING
        // ─────────────────────────────────────────────────
        System.out.println("\n▬▬▬ STEP 5: Exception Handling Demos ▬▬▬");

        // Case A: Try to exit with an invalid ticket
        System.out.println("\n  [Test A] Processing exit with invalid ticket...");
        lot.processExitSimulated("INVALID-TICKET", hourlyPricing, 1);

        // Case B: Try to park a car when all car spots on Floor 1 are full
        System.out.println("\n  [Test B] Filling remaining car spots then trying one more...");
        Vehicle car3 = new Car("DL-01-MN-3344");
        Vehicle car4 = new Car("GJ-06-OP-5566");
        Vehicle car5 = new Car("RJ-14-QR-7788");
        Vehicle car6 = new Car("UP-32-ST-9900"); // This might fail if all spots are taken

        lot.parkVehicle(car3);
        lot.parkVehicle(car4);
        lot.parkVehicle(car5);
        Ticket ticketCar6 = lot.parkVehicle(car6); // May or may not succeed

        // Case C: Try to park in an already occupied spot directly
        System.out.println("\n  [Test C] Attempting to park in an occupied spot...");
        try {
            ParkingSpot occupiedSpot = floor1.getSpots().get(1); // F1-C02 (car2 is there)
            if (occupiedSpot.isOccupied()) {
                occupiedSpot.park(new Car("XX-00-ZZ-0000"));
            }
        } catch (IllegalStateException e) {
            System.out.println("  ✖ Exception caught: " + e.getMessage());
        }

        // ─────────────────────────────────────────────────
        // 6. REMAINING EXITS
        // ─────────────────────────────────────────────────
        System.out.println("\n▬▬▬ STEP 6: Processing Remaining Exits ▬▬▬");

        // Use a different rate for demonstration
        PricingStrategy premiumPricing = new HourlyPricingStrategy(50.0);
        System.out.println("  ℹ Premium Pricing: " + premiumPricing);

        lot.processExitSimulated(ticketCar2.getTicketId(), premiumPricing, 2);  // 2 hrs @ ₹50
        lot.processExitSimulated(ticketBike2.getTicketId(), hourlyPricing, 4);  // 4 hrs @ ₹30
        lot.processExitSimulated(ticketTruck2.getTicketId(), premiumPricing, 8); // 8 hrs @ ₹50

        // Final status
        lot.displayStatus();

        // ─────────────────────────────────────────────────
        // 7. SUMMARY
        // ─────────────────────────────────────────────────
        System.out.println("\n╔══════════════════════════════════════════════════╗");
        System.out.println("║         ✅  ALL OPERATIONS COMPLETED  ✅         ║");
        System.out.println("╚══════════════════════════════════════════════════╝");
        System.out.println("\n  OOP Concepts Demonstrated:");
        System.out.println("  ┌─────────────────────────────────────────────┐");
        System.out.println("  │ 1. Abstraction   → Vehicle, PricingStrategy│");
        System.out.println("  │ 2. Encapsulation → Private fields, getters │");
        System.out.println("  │ 3. Inheritance   → Car, Bike, Truck        │");
        System.out.println("  │ 4. Polymorphism  → Strategy pattern, upcas │");
        System.out.println("  │ 5. Composition   → Lot→Floor→Spot, Ticket  │");
        System.out.println("  └─────────────────────────────────────────────┘");
    }
}
