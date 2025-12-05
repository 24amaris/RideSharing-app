public class Car extends Vehicle {
    public Car(int id, int location) {
        super(id, location);
    }

    @Override
    public boolean canTakeTrip(int tripDistance) {
        return true; // cars always ok
    }

    @Override
    public String toString() {
        return "Car #" + id + " at " + location;
    }
}
