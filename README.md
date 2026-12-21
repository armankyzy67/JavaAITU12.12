# Public Transport Management System

Java OOP assignments (Assignment 1 and 2).

## Classes
- **Vehicle** (abstract) — number, route, capacity. Abstract method `getFare()`.
- **Bus** extends Vehicle — has wifi or not, fare 100 tg.
- **Trolleybus** extends Vehicle — number of wires, fare 80 tg.
- **Commuter** — name, age, balance. Can pay for a ride.
- **TransportService** — data pool of vehicles (`ArrayList<Vehicle>`): add, search by number, filter by capacity, sort by capacity.
- **Main** — demonstrates everything.

## OOP
- Abstraction: abstract class `Vehicle`
- Encapsulation: private fields with getters and setters
- Inheritance: `Bus` and `Trolleybus` extend `Vehicle`
- Polymorphism: Bus and Trolleybus are saved as `Vehicle`, `getFare()` and `toString()` work differently
- `toString()`, `equals()`, `hashCode()` are overridden

## Run
Open the project in IntelliJ IDEA and run `Main`.
