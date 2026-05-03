package gymmanagement;

public class Trainer extends Person {

    private int trainerId;

    public Trainer(int id, String name, String email, String phone) {
        super(name, email, phone);
        this.trainerId = id;
    }

    public void display() {
        System.out.println("Trainer ID: " + trainerId + " Name: " + name);
    }
}