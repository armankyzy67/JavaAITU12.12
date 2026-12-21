// abstract class - parent of Bus and Trolleybus
public abstract class Vehicle implements Comparable<Vehicle> {
    private String number;
    private String route;
    private int capacity;

    public Vehicle(String number, String route, int capacity) {
        this.number = number;
        this.route = route;
        this.capacity = capacity;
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
        this.capacity = capacity;
    }

    // each child class has its own price
    public abstract int getFare();

    // for sorting by capacity
    @Override
    public int compareTo(Vehicle other) {
        return this.capacity - other.capacity;
    }

    @Override
    public String toString() {
        return number + " " + route + ", capacity " + capacity + ", fare " + getFare();
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Vehicle)) {
            return false;
        }
        Vehicle other = (Vehicle) o;
        return number.equals(other.number);
    }

    @Override
    public int hashCode() {
        return number.hashCode();
    }
}
