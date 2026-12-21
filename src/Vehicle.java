import java.util.Objects;

public abstract class Vehicle implements Comparable<Vehicle> {
    private String number;
    private String route;
    private int capacity;
    private int passengers;

    public Vehicle(String number, String route, int capacity) {
        this.number = number;
        this.route = route;
        this.capacity = capacity;
        this.passengers = 0;
    }

    public String getNumber() {
        return number;
    }

    public void setNumber(String number) {
        this.number = number;
    }

    public String getRoute() {
        return route;
    }

    public void setRoute(String route) {
        this.route = route;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        if (capacity > 0) {
            this.capacity = capacity;
        }
    }

    public int getPassengers() {
        return passengers;
    }

    public boolean isFull() {
        return passengers >= capacity;
    }

    public void addPassenger() {
        if (!isFull()) {
            passengers++;
        }
    }

    // every type of vehicle has its own fare and type name
    public abstract double getFare();

    public abstract String getType();

    @Override
    public int compareTo(Vehicle other) {
        return this.capacity - other.capacity;
    }

    @Override
    public String toString() {
        return getType() + " " + number + " (" + route + "), passengers: "
                + passengers + "/" + capacity + ", fare: " + getFare() + " tg";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Vehicle other = (Vehicle) o;
        return number.equals(other.number);
    }

    @Override
    public int hashCode() {
        return Objects.hash(number);
    }
}
