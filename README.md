# 🅿 Parking Lot Management System

A **college-submission ready** Java Object-Oriented Parking Lot Management System that demonstrates all five core OOP principles through a realistic parking lot simulation.

---

## 📋 Table of Contents

- [Overview](#overview)
- [UML Class Diagram](#uml-class-diagram)
- [OOP Concepts Used](#oop-concepts-used)
- [Project Structure](#project-structure)
- [How to Run](#how-to-run)
- [Sample Output](#sample-output)
- [Class Descriptions](#class-descriptions)

---

## Overview

This system simulates a multi-floor parking lot where vehicles (Cars, Bikes, Trucks) can:
- **Enter** → Find an available spot → Get a parking ticket
- **Exit** → Calculate duration → Compute fee → Free the spot

The pricing model uses the **Strategy Design Pattern**, making it easy to add new pricing strategies (e.g., flat-rate, dynamic pricing) without modifying existing code.

---

## UML Class Diagram (Text Form)

```
┌──────────────────────────────────┐
│       <<abstract>> Vehicle       │
├──────────────────────────────────┤
│ - licenseNumber: String          │
│ - type: String                   │
├──────────────────────────────────┤
│ + getLicenseNumber(): String     │
│ + getType(): String              │
│ + toString(): String             │
└────────────┬─────────────────────┘
             │ extends
    ┌────────┼────────┐
    │        │        │
┌───┴───┐ ┌──┴──┐ ┌───┴───┐
│  Car  │ │Bike │ │ Truck │
└───────┘ └─────┘ └───────┘


┌──────────────────────────────────┐
│      <<interface>>               │
│      PricingStrategy             │
├──────────────────────────────────┤
│ + calculate(duration): double    │
└────────────┬─────────────────────┘
             │ implements
┌────────────┴─────────────────────┐
│    HourlyPricingStrategy         │
├──────────────────────────────────┤
│ - ratePerHour: double            │
├──────────────────────────────────┤
│ + calculate(duration): double    │
└──────────────────────────────────┘


┌──────────────────────────────────┐        ┌─────────────────────────────────┐
│          ParkingLot              │        │         ParkingFloor            │
├──────────────────────────────────┤        ├─────────────────────────────────┤
│ - name: String                   │ 1    * │ - id: String                    │
│ - floors: List<ParkingFloor>     │◆───────│ - spots: List<ParkingSpot>      │
│ - activeTickets: Map<String,     │        ├─────────────────────────────────┤
│                   Ticket>        │        │ + addSpot(spot): void           │
├──────────────────────────────────┤        │ + getAvailableSpot(type):       │
│ + addFloor(floor): void          │        │              ParkingSpot        │
│ + findSpot(type): ParkingSpot    │        │ + getAvailableSpotCount(type):  │
│ + parkVehicle(v): Ticket         │        │              int                │
│ + processExit(id, strategy):     │        └───────────────┬─────────────────┘
│              double              │                        │ 1    *
│ + displayStatus(): void          │                        ◆
└──────────────────────────────────┘        ┌───────────────┴─────────────────┐
                                            │         ParkingSpot             │
┌──────────────────────────────────┐        ├─────────────────────────────────┤
│            Ticket                │        │ - id: String                    │
├──────────────────────────────────┤ 1    1 │ - isOccupied: boolean           │
│ - ticketId: String               │◇───────│ - type: String                  │
│ - entryTime: LocalDateTime       │        │ - parkedVehicle: Vehicle        │
│ - spot: ParkingSpot              │        ├─────────────────────────────────┤
├──────────────────────────────────┤        │ + park(vehicle): void           │
│ + getDurationMinutes(): long     │        │ + leave(): void                 │
│ + getFormattedEntryTime(): String│        │ + isOccupied(): boolean         │
└──────────────────────────────────┘        └─────────────────────────────────┘

Relationships:
  ◆ ─── Composition (strong ownership: parent manages lifecycle)
  ◇ ─── Aggregation (weak reference: ticket references a spot)
  ──── Inheritance / Implementation
```

---

## OOP Concepts Used

| # | Concept          | Where Used                                                        | Explanation                                                                                                                 |
|---|------------------|-------------------------------------------------------------------|-----------------------------------------------------------------------------------------------------------------------------|
| 1 | **Abstraction**  | `Vehicle` (abstract class), `PricingStrategy` (interface)          | Abstract class prevents direct instantiation; interface defines a contract without implementation details.                  |
| 2 | **Encapsulation** | All classes — fields are `private` with `public` getters          | Internal state is hidden; external code interacts only through controlled methods (`park()`, `leave()`, `calculate()`).     |
| 3 | **Inheritance**  | `Car`, `Bike`, `Truck` extend `Vehicle`                           | Subclasses inherit `licenseNumber` and `type` from the parent, avoiding code duplication.                                   |
| 4 | **Polymorphism** | `parkVehicle(Vehicle v)`, `PricingStrategy` interface             | A single method handles all vehicle types; pricing strategy can be swapped at runtime without modifying calling code.       |
| 5 | **Composition**  | `ParkingLot` has `ParkingFloor`s; `ParkingFloor` has `ParkingSpot`s | Strong HAS-A relationships — deleting a lot removes its floors and spots. Ticket also references a ParkingSpot.            |

---

## Project Structure

```
ParkingLotSystem/
├── README.md
└── src/
    ├── Vehicle.java              ← Abstract base class
    ├── Car.java                  ← Extends Vehicle
    ├── Bike.java                 ← Extends Vehicle
    ├── Truck.java                ← Extends Vehicle
    ├── ParkingSpot.java          ← Individual parking spot
    ├── ParkingFloor.java         ← Floor containing spots
    ├── ParkingLot.java           ← Top-level lot manager
    ├── Ticket.java               ← Parking ticket
    ├── PricingStrategy.java      ← Interface (Strategy Pattern)
    ├── HourlyPricingStrategy.java← Concrete pricing strategy
    └── Main.java                 ← Entry point / Driver program
```

---

## How to Run

### Prerequisites
- **Java JDK 8** or higher installed
- Any terminal / command prompt

### Option 1: Command Line

```bash
# Navigate to the src directory
cd ParkingLotSystem/src

# Compile all Java files
javac *.java

# Run the main program
java Main
```

### Option 2: IntelliJ IDEA
1. Open IntelliJ IDEA → **File → Open** → Select the `ParkingLotSystem` folder.
2. Mark `src` as **Sources Root** (right-click `src` → Mark Directory as → Sources Root).
3. Right-click `Main.java` → **Run 'Main.main()'**.

### Option 3: Eclipse
1. **File → Import → General → Existing Projects into Workspace**.
2. Select the `ParkingLotSystem` folder.
3. Right-click `Main.java` → **Run As → Java Application**.

### Option 4: VS Code
1. Install the **Extension Pack for Java**.
2. Open the `ParkingLotSystem` folder.
3. Open `Main.java` → Click the **Run** button above `main()`.

---

## Sample Output

```
╔══════════════════════════════════════════════════╗
║    🅿  PARKING LOT MANAGEMENT SYSTEM  🅿         ║
║    ─── Object-Oriented Design in Java ───       ║
╚══════════════════════════════════════════════════╝

▬▬▬ STEP 1: Setting up the Parking Lot ▬▬▬
  ✔ Added Floor-1 to City Centre Parking
  ✔ Added Floor-2 to City Centre Parking

═════════════════════════════════════════════
  🅿  PARKING LOT STATUS: City Centre Parking
═════════════════════════════════════════════

  📁 Floor-1
    CAR spots available  : 3
    BIKE spots available : 2
    TRUCK spots available: 1

  📁 Floor-2
    CAR spots available : 2
    BIKE spots available : 2
    TRUCK spots available: 2

  🎫 Active tickets: 0
═════════════════════════════════════════════

▬▬▬ STEP 2: Vehicle Entry ▬▬▬

► ENTRY: CAR [KA-01-AB-1234]
  ℹ Found available spot F1-C01 on Floor-1
  ✔ Vehicle CAR [KA-01-AB-1234] parked at spot F1-C01
  🎫 Ticket generated: TKT-XXXXXXXX

► ENTRY: CAR [MH-12-CD-5678]
  ℹ Found available spot F1-C02 on Floor-1
  ✔ Vehicle CAR [MH-12-CD-5678] parked at spot F1-C02
  🎫 Ticket generated: TKT-XXXXXXXX

► ENTRY: BIKE [KA-05-EF-9012]
  ℹ Found available spot F1-B01 on Floor-1
  ✔ Vehicle BIKE [KA-05-EF-9012] parked at spot F1-B01
  🎫 Ticket generated: TKT-XXXXXXXX

► ENTRY: TRUCK [AP-28-JK-7890]
  ℹ Found available spot F1-T01 on Floor-1
  ✔ Vehicle TRUCK [AP-28-JK-7890] parked at spot F1-T01
  🎫 Ticket generated: TKT-XXXXXXXX

...

▬▬▬ STEP 4: Vehicle Exit & Fee Calculation ▬▬▬
  ℹ Pricing: HourlyPricing @ ₹30.00/hour

◄ EXIT: Ticket TKT-XXXXXXXX
  ℹ Simulated duration: 3 hour(s)
  💰 Parking fee: ₹90.00
  ✔ Vehicle CAR [KA-01-AB-1234] left spot F1-C01

◄ EXIT: Ticket TKT-XXXXXXXX
  ℹ Simulated duration: 1 hour(s)
  💰 Parking fee: ₹30.00
  ✔ Vehicle BIKE [KA-05-EF-9012] left spot F1-B01

◄ EXIT: Ticket TKT-XXXXXXXX
  ℹ Simulated duration: 5 hour(s)
  💰 Parking fee: ₹150.00
  ✔ Vehicle TRUCK [AP-28-JK-7890] left spot F1-T01

▬▬▬ STEP 5: Exception Handling Demos ▬▬▬

  [Test A] Processing exit with invalid ticket...
  ✖ Invalid ticket ID: INVALID-TICKET

  [Test C] Attempting to park in an occupied spot...
  ✖ Exception caught: Spot F1-C02 is already occupied!

╔══════════════════════════════════════════════════╗
║         ✅  ALL OPERATIONS COMPLETED  ✅         ║
╚══════════════════════════════════════════════════╝
```

*(Ticket IDs are auto-generated UUIDs and will differ on each run.)*

---

## Class Descriptions

| Class                    | Type       | Responsibility                                                     |
|--------------------------|------------|--------------------------------------------------------------------|
| `Vehicle`                | Abstract   | Base for all vehicles; holds license number and type.              |
| `Car`                    | Concrete   | Represents a car; inherits from Vehicle.                           |
| `Bike`                   | Concrete   | Represents a bike; inherits from Vehicle.                          |
| `Truck`                  | Concrete   | Represents a truck; inherits from Vehicle.                         |
| `ParkingSpot`            | Concrete   | Manages a single spot — park/leave operations with validation.     |
| `ParkingFloor`           | Concrete   | Groups spots on a floor; provides availability queries.            |
| `ParkingLot`             | Concrete   | Orchestrates entry/exit, manages floors and active tickets.        |
| `Ticket`                 | Concrete   | Records entry time and assigned spot; calculates duration.         |
| `PricingStrategy`        | Interface  | Defines the contract for fee calculation (Strategy Pattern).       |
| `HourlyPricingStrategy`  | Concrete   | Implements hourly rate-based fee calculation.                      |
| `Main`                   | Driver     | Entry point — demonstrates all features and OOP concepts.          |

---

## Design Patterns Used

- **Strategy Pattern** — `PricingStrategy` interface + `HourlyPricingStrategy`
  - Allows swapping pricing algorithms at runtime
  - Easy to extend with new strategies (e.g., `FlatRatePricingStrategy`, `DynamicPricingStrategy`)

---

## Author

Built as a Java OOP demonstration project.

---

## License

This project is for educational purposes. Free to use and modify.
