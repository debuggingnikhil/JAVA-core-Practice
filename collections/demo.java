package collections;

import java.util.List;
import java.util.ArrayList;

public class demo {
    public static void main(String args[]) {

        List<String> students = new ArrayList<>();

        students.add("Nikhil");
        students.add("Nidhi");
        students.add("Rahul");
        students.add("Nikhil");

        System.out.println("all students");
        // for (int i = 0; i < students.size(); i++) {
        // System.out.println(students);
        for (String student : students) {
            System.out.println(student);
        }
    }
}
