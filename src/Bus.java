public class Bus extends Vehicle {
    private boolean hasWifi;

    public Bus(String number, String route, int capacity, boolean hasWifi) {
        super(number, route, capacity);
        this.hasWifi = hasWifi;
    }

    public boolean isHasWifi() {
        return hasWifi;
    }

    public void setHasWifi(boolean hasWifi) {
        this.hasWifi = hasWifi;
    }

    @Override
    public double getFare() {
        return 100;
    }

    @Override
    public String getType() {
        return "Bus";
    }

    @Override
    public String toString() {
        return super.toString() + ", wifi: " + (hasWifi ? "yes" : "no");
    }
}
