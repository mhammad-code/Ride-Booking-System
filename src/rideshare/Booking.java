package rideshare;

public class Booking {
    private Passenger passenger;
    private Driver driver;
    private Ride ride;
    private String paymentMethod;
    private boolean accepted;
    private boolean completed;

    public Booking(Passenger passenger, Driver driver, Ride ride, String paymentMethod){
        this.passenger = passenger;
        this.driver = driver;
        this.ride = ride;
        this.paymentMethod = paymentMethod;
        this.accepted = false;
        this.completed = false;
    }

    public Passenger getPassenger(){ return passenger; }
    public Driver getDriver(){ return driver; }
    public Ride getRide(){ return ride; }
    public String getPaymentMethod(){ return paymentMethod; }

    public boolean isAccepted(){ return accepted; }
    public void acceptRide(){ accepted = true; }

    public boolean isCompleted(){ return completed; }
    public void completeRide(){ completed = true; }
}
