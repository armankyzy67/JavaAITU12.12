# Public Transport Management System

Java OOP assignments (Assignment 1 and 2).

## Classes
- **Vehicle** (abstract) — number, route, capacity, passengers. Abstract methods `getFare()` and `getType()`.
- **Bus** extends Vehicle — has wifi or not, fare 100 tg.
- **Trolleybus** extends Vehicle — number of wires, fare 80 tg.
- **Commuter** — name, age, balance. Can top up and pay.
- **TransportService** — data pool of vehicles (`ArrayList<Vehicle>`): add, search by number, filter by type and capacity, sort by capacity, rides.
- **Main** — demonstrates everything.

## OOP
- Abstraction: abstract class `Vehicle`
- Encapsulation: private fields with getters and setters
- Inheritance: `Bus` and `Trolleybus` extend `Vehicle`
- Polymorphism: list of `Vehicle` holds both types, `getFare()` and `toString()` work differently
- `toString()`, `equals()`, `hashCode()` are overridden

## Run
Open the project in IntelliJ IDEA and run `Main`.
