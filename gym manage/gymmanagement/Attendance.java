package gymmanagement;

public class Attendance {

    private int id;
    private int memberId;
    private String checkin;

    public Attendance(int id, int memberId, String checkin) {
        this.id = id;
        this.memberId = memberId;
        this.checkin = checkin;
    }

    public void display() {
        System.out.println("Member " + memberId + " checked in at " + checkin);
    }
}