package rideshare;

public class AutoRide extends Ride {
    public AutoRide(String pickup, String drop){
        super(pickup, drop);
        calculateFare();
    }

    @Override
    public void calculateFare(){
        fare = 70 + 15 * Math.random() * 5; // example calculation
    }
}
