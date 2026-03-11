package rideshare;
import java.util.ArrayList;

public class UserManager {
    private ArrayList<Passenger> passengers;
    private ArrayList<Driver> drivers;

    public UserManager(){
        passengers = new ArrayList<>();
        drivers = new ArrayList<>();
    }

    public boolean registerUser(Passenger p){
        for(Passenger existing : passengers){
            if(existing.getEmail().equals(p.getEmail())) return false;
        }
        passengers.add(p);
        return true;
    }

    public boolean registerUser(Driver d){
        for(Driver existing : drivers){
            if(existing.getEmail().equals(d.getEmail())) return false;
        }
        drivers.add(d);
        return true;
    }

    public User authenticate(String email, String password){
        for(Passenger p : passengers){
            if(p.login(email, password)) return p;
        }
        for(Driver d : drivers){
            if(d.login(email, password)) return d;
        }
        return null;
    }

    public ArrayList<Driver> getDrivers(){ return drivers; }
    public ArrayList<Passenger> getPassengers(){ return passengers; }

    public int getPassengerCount(){ return passengers.size(); }
    public int getDriverCount(){ return drivers.size(); }
}
