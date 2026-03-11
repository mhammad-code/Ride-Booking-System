package rideshare;

public class BikeRide extends Ride {
    public BikeRide(String pickup, String drop){
        super(pickup, drop);
        calculateFare();
    }

    @Override
    public void calculateFare(){
        fare = 50 + 10 * Math.random() * 5; // example calculation
    }
}
