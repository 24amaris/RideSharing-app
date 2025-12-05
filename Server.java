import java.util.HashMap;
import java.util.Map;

public class Server implements IServer{
    private Map<Integer, IUser> users = new HashMap<>();
    private Map<Integer, Vehicle> vehicles = new HashMap<>();

    public Server()
    {

    }

    public void RegisterUser(IUser user)
    {
        if(users.containsKey(user.getId())) return;
        for (IUser existingUser:users.values()) {
            existingUser.ReceiveMessage(user.getName(), " is logged in");
        }

        users.put(user.getId(), user);
    }

    public void Unregister(IUser user)
    {
        if(!users.containsKey(user.getId())) return;
        users.remove(user.getId());
    }

    public void SendMessage(int userIdSender, int userIdReceiver, String message){
        IUser user = users.get(userIdReceiver);
        if(user==null || user.getIsBusy()) return;
        IUser senderUser = users.get(userIdSender);
        user.ReceiveMessage(senderUser.getName(), message);
    }

    public void registerVehicle(Vehicle v) {
        vehicles.put(v.getId(), v);
    }

    public Vehicle[] getClosestVehicles(int clientLocation, int tripDistance) {
        return vehicles.values().stream()
                .filter(v -> !v.isBusy())
                .filter(v -> v.canTakeTrip(tripDistance))
                .sorted((a,b) -> Integer.compare(
                        a.distanceTo(clientLocation),
                        b.distanceTo(clientLocation)))
                .limit(3)
                .toArray(Vehicle[]::new);
    }

}
