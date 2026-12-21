import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        TransportService service = new TransportService("City Transport", "Astana");

        // polymorphism: Bus and Trolleybus are stored as Vehicle
        service.addVehicle(new Bus("12", "Center - Airport", 40, true));
        service.addVehicle(new Bus("21", "AITU - Expo", 2, false));
        service.addVehicle(new Trolleybus("T3", "Mega - Station", 60, 2));
        service.addVehicle(new Trolleybus("T7", "Baiterek - Park", 25, 2));
        service.addVehicle(new Bus("12", "Center - Airport", 40, true)); // duplicate

        System.out.println(service);
        System.out.println("All vehicles:");
        service.printAll();

        // searching
        System.out.println("\nSearch T3: " + service.findByNumber("T3"));
        System.out.println("Search 99: " + service.findByNumber("99"));

        // filtering
        System.out.println("\nOnly buses:");
        for (Vehicle v : service.filterByType("Bus")) {
            System.out.println("  " + v);
        }
        System.out.println("Capacity 30 or more:");
        ArrayList<Vehicle> big = service.filterByMinCapacity(30);
        for (Vehicle v : big) {
            System.out.println("  " + v);
        }

        // sorting
        service.sortByCapacity();
        System.out.println("\nSorted by capacity:");
        service.printAll();

        // rides (fare depends on vehicle type)
        Commuter c1 = new Commuter("Malika", 18, 500);
        Commuter c2 = new Commuter("Ali", 20, 50);
        Commuter c3 = new Commuter("Malika", 18, 0);
        System.out.println();
        service.ride(c1, "12");
        service.ride(c1, "T3");
        service.ride(c2, "21");
        System.out.println(c1);
        System.out.println(c2);

        // equals and hashCode
        Vehicle a = new Bus("12", "Center - Airport", 40, true);
        Vehicle b = service.findByNumber("12");
        System.out.println("\na == b: " + (a == b));
        System.out.println("a.equals(b): " + a.equals(b));
        System.out.println("same hashCode: " + (a.hashCode() == b.hashCode()));
        System.out.println("c1.equals(c3): " + c1.equals(c3));
        System.out.println("c1.equals(c2): " + c1.equals(c2));
    }
}
