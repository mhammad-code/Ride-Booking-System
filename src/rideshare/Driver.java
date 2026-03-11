package rideshare;
import java.util.ArrayList;

public class Driver extends User {
    private ArrayList<Booking> rides;
    private String vehicle;

    public Driver(String name, String email, String password, String vehicle){
        super(name, email, password);
        this.vehicle = vehicle;
        rides = new ArrayList<>();
    }

    public void addRide(Booking b){
        rides.add(b);
    }

    public ArrayList<Booking> getRides(){
        return rides;
    }

    public String getVehicle(){ return vehicle; }
}
