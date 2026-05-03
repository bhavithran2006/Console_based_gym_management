package gymmanagement;

import java.io.*;
import java.util.ArrayList;

public class FileUtil {

    public static void saveMembers(ArrayList<Member> list) {
        try {
            FileWriter fw = new FileWriter("members.txt");

            for (Member m : list) {
                fw.write(m.toFileString() + "\n");
            }

            fw.close();
        } catch (Exception e) {
            System.out.println("Error saving file");
        }
    }

    public static ArrayList<Member> loadMembers() {
        ArrayList<Member> list = new ArrayList<>();

        try {
            BufferedReader br = new BufferedReader(new FileReader("members.txt"));
            String line;

            while ((line = br.readLine()) != null) {
                list.add(Member.fromFileString(line));
            }

            br.close();
        } catch (Exception e) {
            System.out.println("No previous data found.");
        }

        return list;
    }
}