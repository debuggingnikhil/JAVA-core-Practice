package collections;

import java.util.Map;
import java.util.HashMap;

public class map {
    public static void main(String args[]) {
        Map<Integer, String> students = new HashMap<>();
        students.put(101, "nikhil");
        students.put(102, "nidhi");
        students.put(103, "arti");
        // System.out.println(students);
        for (int i = 0; i < students.size(); i++) {
            System.out.println(students);

        }

    }
}