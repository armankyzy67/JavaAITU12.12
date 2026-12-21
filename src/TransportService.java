import java.util.ArrayList;
import java.util.Collections;

public class TransportService {
    private String city;
    private ArrayList<Vehicle> vehicles = new ArrayList<>(); // data pool

    public TransportService(String city) {
        this.city = city;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public void add(Vehicle v) {
        vehicles.add(v);
    }

    public void printAll() {
        for (Vehicle v : vehicles) {
            System.out.println(v);
        }
    }

    // searching
    public Vehicle search(String number) {
        for (Vehicle v : vehicles) {
            if (v.getNumber().equals(number)) {
                return v;
            }
        }
        return null;
    }

    // filtering
    public void printBig(int minCapacity) {
        for (Vehicle v : vehicles) {
            if (v.getCapacity() >= minCapacity) {
                System.out.println(v);
            }
        }
    }

    // sorting
    public void sort() {
        Collections.sort(vehicles);
    }
}
