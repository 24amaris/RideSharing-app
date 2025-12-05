public abstract class Vehicle {
    protected int id;
    protected int location;
    protected boolean busy;

    public Vehicle(int id, int location) {
        this.id = id;
        this.location = location;
    }

    public int getId() { return id; }
    public int getLocation() { return location; }
    public boolean isBusy() { return busy; }
    public void setBusy(boolean b) { busy = b; }

    public int distanceTo(int clientLocation) {
        return Math.abs(clientLocation - location);
    }

    public abstract boolean canTakeTrip(int tripDistance);
}
