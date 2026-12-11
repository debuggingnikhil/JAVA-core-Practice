package collections;

import java.util.ArrayList;
import java.util.List;

public class listmethod {
    public static void main(String args[]) {

        List<String> students = new ArrayList<>();

        // Adding
        students.add("Nikhil");
        students.add("Nidhi");
        students.add("Rahul");

        // Accessing
        System.out.println(students.get(0));

        // Updating
        students.set(1, "Aman");

        // Adding at a particular index
        students.add(1, "Priya");

        // Checking
        System.out.println(students.contains("nikhil"));

        // Removing
        students.remove("rahul");

        // Size
        System.out.println(students.size());

        // Final list
        System.out.println(students);
    }
}
