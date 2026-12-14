# Public Transport Management System

Assignment 1 — Java OOP basics.

## Classes
- **Bus** — bus number, route, capacity, passengers, fare. Can board/drop passengers. Compared by capacity (`compareTo`), equal if same bus number (`equals`).
- **Commuter** — card ID, name, age, balance. Can top up and pay. Students (<18) and pensioners (63+) pay half. Equal if same card ID.
- **TransportService** — holds a list of buses, lets commuters take rides, counts revenue, finds the largest bus, sorts buses.
- **Main** — creates objects, prints them, runs rides and compares objects.

## Run
Open the folder in IntelliJ IDEA and run `Main`, or:
```
javac -d out src/*.java
java -cp out Main
```
