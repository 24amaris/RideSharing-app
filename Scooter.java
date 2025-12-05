public class Scooter extends Vehicle {

    private int maxKm;

    public Scooter(int id, int location, int maxKm) {
        super(id, location);
        this.maxKm = maxKm;
    }

    @Override
    public boolean canTakeTrip(int tripDistance) {
        return maxKm >= tripDistance * 0.5;
    }

    @Override
    public String toString() {
        return "Scooter #" + id + " at " + location + " (max " + maxKm + " km)";
    }
}
