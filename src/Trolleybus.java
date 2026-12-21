public class Trolleybus extends Vehicle {
    private int wires;

    public Trolleybus(String number, String route, int capacity, int wires) {
        super(number, route, capacity);
        this.wires = wires;
    }

    public int getWires() {
        return wires;
    }

    public void setWires(int wires) {
        this.wires = wires;
    }

    @Override
    public int getFare() {
        return 80;
    }

    @Override
    public String toString() {
        return "Trolleybus " + super.toString() + ", wires " + wires;
    }
}
