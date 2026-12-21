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
    public double getFare() {
        return 80;
    }

    @Override
    public String getType() {
        return "Trolleybus";
    }

    @Override
    public String toString() {
        return super.toString() + ", wires: " + wires;
    }
}
