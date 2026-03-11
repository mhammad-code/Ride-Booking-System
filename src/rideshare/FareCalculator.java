package rideshare;

public class FareCalculator {

    public static double calculate(Ride ride) {
        // already Ride classes calculate fare individually
        return ride.getFare();
    }
}
