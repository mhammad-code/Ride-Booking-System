package rideshare;

import java.util.ArrayList;

public class PaymentManager {
    private ArrayList<Payment> paymentHistory;
    
    public PaymentManager() {
        paymentHistory = new ArrayList<>();
    }
    
    // 1. Create payment
    public Payment createPayment(double amount, String method) {
        String paymentId = "PAY" + System.currentTimeMillis();
        Payment payment = new Payment(paymentId, amount, method);
        paymentHistory.add(payment);
        return payment;
    }
    
    // 2. Process payment
    public boolean processPayment(Payment payment) {
        try {
            payment.processPayment();
            System.out.println("Payment processed: " + payment.getPaymentId());
            return true;
        } catch (Exception e) {
            System.out.println("Payment failed: " + e.getMessage());
            return false;
        }
    }
    
    // 3. Get payment by ID
    public Payment getPaymentById(String paymentId) {
        for (Payment payment : paymentHistory) {
            if (payment.getPaymentId().equals(paymentId)) {
                return payment;
            }
        }
        return null;
    }
    
    // 4. Get all payments for a ride
    public ArrayList<Payment> getPaymentsForRide(String rideId) {
        ArrayList<Payment> ridePayments = new ArrayList<>();
        // Implementation depends on your data structure
        return ridePayments;
    }
    
    // 5. Calculate total revenue
    public double calculateTotalRevenue() {
        double total = 0;
        for (Payment payment : paymentHistory) {
            total += payment.getAmount();
        }
        return total;
    }
    
    // 6. Get payment statistics
    public void showPaymentStats() {
        System.out.println("\n=== Payment Statistics ===");
        System.out.println("Total Payments: " + paymentHistory.size());
        System.out.println("Total Revenue: Rs." + calculateTotalRevenue());
        
        // Count by method
        int cashCount = 0, cardCount = 0, digitalCount = 0;
        
        for (Payment payment : paymentHistory) {
            switch (payment.getMethod().toLowerCase()) {
                case "cash": cashCount++; break;
                case "card": cardCount++; break;
                case "digital": digitalCount++; break;
            }
        }
        
        System.out.println("\nBy Payment Method:");
        System.out.println("Cash: " + cashCount);
        System.out.println("Card: " + cardCount);
        System.out.println("Digital: " + digitalCount);
    }
}