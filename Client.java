public class Client extends User {

    private int location;

    public Client(int id, String name, IServer server, int location) {
        super(id, name, server);
        this.location = location;
    }

    public void requestRide(int tripDistance) {
        Server srv = (Server) getServer();
        Vehicle[] options = srv.getClosestVehicles(location, tripDistance);

        System.out.println("\nClosest valid vehicles for trip of " + tripDistance + " km:");
        for (Vehicle v : options) {
            System.out.println(" → " + v);
        }
    }
}
