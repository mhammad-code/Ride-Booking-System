package rideshare;

public class Payment {
    private String paymentId;
    private double amount;
    private String method; // Cash, Card, Digital

    public Payment(String paymentId, double amount, String method) {
        this.paymentId = paymentId;
        this.amount = amount;
        this.method = method;
    }

    public void processPayment() {
        System.out.println("Payment processed successfully!");
        System.out.println("Payment ID: " + paymentId + ", Amount: Rs." + amount + ", Method: " + method);
    }

    public String getPaymentId() { return paymentId; }
    public double getAmount() { return amount; }
    public String getMethod() { return method; }
}
