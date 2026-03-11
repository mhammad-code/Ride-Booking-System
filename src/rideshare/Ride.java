package rideshare;

public abstract class Ride {
    protected String pickup;
    protected String drop;
    protected double fare;

    public Ride(String pickup, String drop){
        this.pickup = pickup;
        this.drop = drop;
    }

    public abstract void calculateFare();

    public double getFare(){ return fare; }
    public String getPickup(){ return pickup; }
    public String getDrop(){ return drop; }
}
