public class Main {
    public static void main(String[] args) {
        // creating objects
        TransportService service = new TransportService("City Bus", "Astana", 100);

        Bus bus1 = new Bus("12", "Center - Airport", 2);
        Bus bus2 = new Bus("21", "AITU - Expo", 40);
        Bus bus3 = new Bus("12", "Center - Airport", 30);

        service.addBus(bus1);
        service.addBus(bus2);

        Commuter c1 = new Commuter("Malika", 18, 500);
        Commuter c2 = new Commuter("Ali", 20, 50);
        Commuter c3 = new Commuter("Aruzhan", 19, 300);

        // output to console
        System.out.println(service);
        System.out.println(bus1);
        System.out.println(bus2);
        System.out.println(c1);
        System.out.println(c2);
        System.out.println(c3);

        // getters and setters
        bus2.setRoute("AITU - Mega");
        System.out.println("New route of bus 21: " + bus2.getRoute());

        // rides
        System.out.println();
        service.ride(c1, "12");
        service.ride(c2, "12");
        c2.topUp(100);
        service.ride(c2, "12");
        service.ride(c3, "12");
        service.ride(c3, "21");
        System.out.println(bus1);
        System.out.println(bus2);

        // comparing objects
        System.out.println();
        if (bus1.getCapacity() > bus2.getCapacity()) {
            System.out.println("Bus 12 is bigger than bus 21");
        } else {
            System.out.println("Bus 21 is bigger than bus 12");
        }

        if (bus1.getBusNumber().equals(bus3.getBusNumber())) {
            System.out.println("bus1 and bus3 have the same number");
        }

        if (c1.getBalance() > c3.getBalance()) {
            System.out.println(c1.getName() + " has more money than " + c3.getName());
        } else {
            System.out.println(c3.getName() + " has more money than " + c1.getName());
        }

        if (c1.getAge() == c2.getAge()) {
            System.out.println(c1.getName() + " and " + c2.getName() + " are the same age");
        } else {
            System.out.println(c1.getName() + " and " + c2.getName() + " are different ages");
        }
    }
}
