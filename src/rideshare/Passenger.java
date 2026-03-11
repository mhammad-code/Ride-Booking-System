package rideshare;
import java.util.ArrayList;

public class Passenger extends User {
    private ArrayList<Booking> bookings;

    public Passenger(String name, String email, String password){
        super(name, email, password);
        bookings = new ArrayList<>();
    }

    public void addBooking(Booking b){
        bookings.add(b);
    }

    public ArrayList<Booking> getBookings(){
        return bookings;
    }
}
