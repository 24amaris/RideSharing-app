public class Main {
    public static void main(String[] args){
        Server server = new Server();

        // CHAT DEMO
        User ionescu = new User(1, "Ionescu", server);
        User andrei  = new User(2, "Andrei", server);
        User alin    = new User(3, "Alin", server);

        server.RegisterUser(ionescu);
        server.RegisterUser(andrei);
        server.RegisterUser(alin);

        ionescu.SendMessage(3,"Message from Ionescu");
        server.Unregister(alin);
        ionescu.SendMessage(3,"Message from Ionescu");
        ionescu.SendMessage(2,"Message from Ionescu");

        server.RegisterUser(alin);
        alin.setIsBusy(true);
        andrei.SendMessage(3, "Message from Andrei");


        // BOLT DEMO
        System.out.println("\n=== BOLT DEMO ===");

        server.registerVehicle(new Car(1, 10));
        server.registerVehicle(new Scooter(2, 25, 2));
        server.registerVehicle(new Car(3, 50));
        server.registerVehicle(new Scooter(4, 65, 10));
        server.registerVehicle(new Car(5, 95));

        Client client = new Client(10, "Sergiu", server, 40);
        server.RegisterUser(client);

        client.requestRide(3); // wants to go 3 km
    }
}
