package gymmanagement;

public class Membership {

    private int id;
    private Member member;
    private Plan plan;

    public Membership(int id, Member member, Plan plan) {
        this.id = id;
        this.member = member;
        this.plan = plan;
    }

    public void display() {
        System.out.println("Membership ID: " + id);
    }
}