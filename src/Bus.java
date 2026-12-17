public class Bus {
    private String busNumber;
    private String route;
    private int capacity;
    private int passengers;

    public Bus(String busNumber, String route, int capacity) {
        this.busNumber = busNumber;
        this.route = route;
        this.capacity = capacity;
        this.passengers = 0;
    }

    public String getBusNumber() {
        return busNumber;
    }

    public void setBusNumber(String busNumber) {
        this.busNumber = busNumber;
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

    public int getPassengers() {
        return passengers;
    }

    public void setPassengers(int passengers) {
        this.passengers = passengers;
    }

    public boolean isFull() {
        return passengers >= capacity;
    }

    public void addPassenger() {
        if (isFull()) {
            System.out.println("Bus " + busNumber + " is full");
        } else {
            passengers++;
        }
    }

    public String toString() {
        return "Bus " + busNumber + " (" + route + "), passengers: " + passengers + "/" + capacity;
    }
}
