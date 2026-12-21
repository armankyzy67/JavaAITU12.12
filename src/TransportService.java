import java.util.ArrayList;
import java.util.Collections;

public class TransportService {
    private String name;
    private String city;
    private ArrayList<Vehicle> vehicles;   // data pool

    public TransportService(String name, String city) {
        this.name = name;
        this.city = city;
        this.vehicles = new ArrayList<>();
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

    public ArrayList<Vehicle> getVehicles() {
        return vehicles;
    }

    public void addVehicle(Vehicle vehicle) {
        if (vehicles.contains(vehicle)) {
            System.out.println(vehicle.getNumber() + " is already in the list");
        } else {
            vehicles.add(vehicle);
        }
    }

    // searching
    public Vehicle findByNumber(String number) {
        for (Vehicle v : vehicles) {
            if (v.getNumber().equals(number)) {
                return v;
            }
        }
        return null;
    }

    // filtering
    public ArrayList<Vehicle> filterByType(String type) {
        ArrayList<Vehicle> result = new ArrayList<>();
        for (Vehicle v : vehicles) {
            if (v.getType().equals(type)) {
                result.add(v);
            }
        }
        return result;
    }

    public ArrayList<Vehicle> filterByMinCapacity(int minCapacity) {
        ArrayList<Vehicle> result = new ArrayList<>();
        for (Vehicle v : vehicles) {
            if (v.getCapacity() >= minCapacity) {
                result.add(v);
            }
        }
        return result;
    }

    // sorting
    public void sortByCapacity() {
        Collections.sort(vehicles);
    }

    public void ride(Commuter commuter, String number) {
        Vehicle v = findByNumber(number);
        if (v == null) {
            System.out.println("Vehicle " + number + " not found");
        } else if (v.isFull()) {
            System.out.println(commuter.getName() + " can't ride, " + number + " is full");
        } else if (commuter.pay(v.getFare())) {
            v.addPassenger();
            System.out.println(commuter.getName() + " is riding " + v.getType() + " " + number
                    + " and paid " + v.getFare() + " tg");
        } else {
            System.out.println(commuter.getName() + " doesn't have enough money");
        }
    }

    public void printAll() {
        for (Vehicle v : vehicles) {
            System.out.println("  " + v);
        }
    }

    @Override
    public String toString() {
        return name + " (" + city + "), vehicles: " + vehicles.size();
    }
}
