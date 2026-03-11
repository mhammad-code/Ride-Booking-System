package rideshare;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class RideManager {
    private ArrayList<Booking> allBookings;
    private Map<Driver, DriverDashboard> activeDriverDashboards; // NEW: Track active dashboards
    
    public RideManager(){
        allBookings = new ArrayList<>();
        activeDriverDashboards = new HashMap<>(); // NEW: Initialize
    }
    
    // NEW: Register driver dashboard when it opens
    public void registerDriverDashboard(Driver driver, DriverDashboard dashboard) {
        activeDriverDashboards.put(driver, dashboard);
        System.out.println("Driver dashboard registered: " + driver.getName());
    }
    
    // NEW: Unregister when dashboard closes
    public void unregisterDriverDashboard(Driver driver) {
        activeDriverDashboards.remove(driver);
    }
    
    // NEW: Check if driver dashboard is open
    public boolean isDriverDashboardOpen(Driver driver) {
        return activeDriverDashboards.containsKey(driver);
    }

    public Booking createBooking(Passenger passenger, Driver driver, Ride ride, String paymentMethod){
        Booking booking = new Booking(passenger, driver, ride, paymentMethod);
        allBookings.add(booking);
        passenger.addBooking(booking);
        driver.addRide(booking);
        
        // NEW: If driver dashboard is open, update it
        DriverDashboard dashboard = activeDriverDashboards.get(driver);
        if (dashboard != null) {
            System.out.println("Updating dashboard for driver: " + driver.getName());
            dashboard.updateDashboard(); // Update the dashboard
        }
        
        return booking;
    }

    public ArrayList<Booking> getAllBookings(){ 
        return allBookings;
    }
}