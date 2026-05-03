package gymmanagement;

public class Member extends Person {

    private int memberId;
    private String status;

    public Member(int memberId, String name, String email, String phone) {
        super(name, email, phone);
        this.memberId = memberId;
        this.status = "Inactive";
    }

    public void register() {
        status = "Active";
    }

    public int getMemberId() {
        return memberId;
    }

    public String toFileString() {
        return memberId + "," + name + "," + email + "," + phone + "," + status;
    }

    public static Member fromFileString(String line) {
        String[] data = line.split(",");
        Member m = new Member(Integer.parseInt(data[0]), data[1], data[2], data[3]);
        m.status = data[4];
        return m;
    }

    public void display() {
        System.out.println(memberId + " - " + name + " (" + status + ")");
    }
}