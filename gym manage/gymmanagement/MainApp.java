package gymmanagement;

import java.util.*;

public class MainApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Member> members = FileUtil.loadMembers();

        int choice;

        do {
            System.out.println("\n===== GYM MENU =====");
            System.out.println("1. Add Member");
            System.out.println("2. View Members");
            System.out.println("3. Save Data");
            System.out.println("4. Exit");

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Name: ");
                    String name = sc.nextLine();

                    System.out.print("Email: ");
                    String email = sc.nextLine();

                    System.out.print("Phone: ");
                    String phone = sc.nextLine();

                    Member m = new Member(id, name, email, phone);
                    m.register();
                    members.add(m);

                    System.out.println("Member Added!");
                    break;

                case 2:
                    for (Member mem : members) {
                        mem.display();
                    }
                    break;

                case 3:
                    FileUtil.saveMembers(members);
                    System.out.println("Data Saved!");
                    break;

                case 4:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice");
            }

        } while (choice != 4);

        sc.close();
    }
}