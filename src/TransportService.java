import java.util.ArrayList;

public class TransportService {
    private String name;
    private String city;
    private double fare;
    private ArrayList<Bus> buses;

    public TransportService(String name, String city, double fare) {
        this.name = name;
        this.city = city;
        this.fare = fare;
        this.buses = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public double getFare() {
        return fare;
    }

    public void setFare(double fare) {
        this.fare = fare;
    }

    public ArrayList<Bus> getBuses() {
        return buses;
    }

    public void addBus(Bus bus) {
        buses.add(bus);
    }

    public Bus findBus(String busNumber) {
        for (Bus bus : buses) {
            if (bus.getBusNumber().equals(busNumber)) {
                return bus;
            }
        }
        return null;
    }

    public void ride(Commuter commuter, String busNumber) {
        Bus bus = findBus(busNumber);
        if (bus == null) {
            System.out.println("Bus " + busNumber + " not found");
        } else if (bus.isFull()) {
            System.out.println(commuter.getName() + " can't ride, bus " + busNumber + " is full");
        } else if (commuter.pay(fare)) {
            bus.addPassenger();
            System.out.println(commuter.getName() + " is riding bus " + busNumber);
        } else {
            System.out.println(commuter.getName() + " doesn't have enough money");
        }
    }

    public String toString() {
        return name + " (" + city + "), buses: " + buses.size() + ", fare: " + fare + " tg";
    }
}
