package gymmanagement;

public class Plan {

    private int planId;
    private String name;
    private double price;

    public Plan(int id, String name, double price) {
        this.planId = id;
        this.name = name;
        this.price = price;
    }

    public double getPrice() {
        return price;
    }

    public void display() {
        System.out.println(planId + " - " + name + " Rs." + price);
    }
}