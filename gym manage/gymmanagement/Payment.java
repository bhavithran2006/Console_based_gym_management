package gymmanagement;

public class Payment {

    private int paymentId;
    private double amount;

    public Payment(int id, double amount) {
        this.paymentId = id;
        this.amount = amount;
    }

    public void display() {
        System.out.println("Payment ID: " + paymentId + " Amount: " + amount);
    }
}