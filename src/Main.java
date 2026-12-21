public class Main {
    public static void main(String[] args) {
        TransportService service = new TransportService("Astana");

        // polymorphism: Bus and Trolleybus are saved as Vehicle
        Vehicle v1 = new Bus("12", "Center - Airport", 40, true);
        Vehicle v2 = new Trolleybus("T3", "Mega - Station", 60, 2);
        Vehicle v3 = new Bus("21", "AITU - Expo", 30, false);
        Vehicle v4 = new Trolleybus("T7", "Baiterek - Park", 25, 2);

        service.add(v1);
        service.add(v2);
        service.add(v3);
        service.add(v4);

        System.out.println("All vehicles:");
        service.printAll();

        System.out.println("\nSearch T3:");
        System.out.println(service.search("T3"));

        System.out.println("\nCapacity 30 or more:");
        service.printBig(30);

        System.out.println("\nSorted by capacity:");
        service.sort();
        service.printAll();

        // polymorphism: getFare() is different for Bus and Trolleybus
        Commuter c1 = new Commuter("Malika", 18, 500);
        c1.pay(v1.getFare());
        c1.pay(v2.getFare());
        System.out.println("\n" + c1);

        // equals and hashCode
        Vehicle v5 = new Bus("12", "Center - Airport", 40, true);
        System.out.println("\nv1 equals v5: " + v1.equals(v5));
        System.out.println("v1 equals v2: " + v1.equals(v2));
        System.out.println("same hashCode: " + (v1.hashCode() == v5.hashCode()));

        Commuter c2 = new Commuter("Malika", 18, 0);
        System.out.println("c1 equals c2: " + c1.equals(c2));
    }
}
