package rideshare;

public class CarRide extends Ride {
    public CarRide(String pickup, String drop){
        super(pickup, drop);
        calculateFare();
    }

    @Override
    public void calculateFare(){
        fare = 100 + 20 * Math.random() * 5; // example calculation
    }
}
