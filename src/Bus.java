public class Bus extends Vehicle {
    private boolean wifi;

    public Bus(String number, String route, int capacity, boolean wifi) {
        super(number, route, capacity);
        this.wifi = wifi;
    }

    public boolean getWifi() {
        return wifi;
    }

    public void setWifi(boolean wifi) {
        this.wifi = wifi;
    }

    @Override
    public int getFare() {
        return 100;
    }

    @Override
    public String toString() {
        return "Bus " + super.toString() + ", wifi " + wifi;
    }
}
