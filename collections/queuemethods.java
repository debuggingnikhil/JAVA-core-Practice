package collections;

import java.util.Queue;
import java.util.LinkedList;
import java.util.Collections;

public class queuemethods {
    public static void main(String args[]) {

        // Creating a Queue
        Queue<String> students = new LinkedList<>();

        // 1. add() - Insert elements
        students.add("Rahul");
        students.add("Aman");
        students.add("Priya");

        System.out.println("Original Queue: " + students);

        // 2. offer() - Insert elements
        students.offer("Nidhi");
        students.offer("Rohan");

        System.out.println("After offer(): " + students);

        // 3. peek() - View the head element
        System.out.println("Peek: " + students.peek());

        // 4. element() - View the head element
        System.out.println("Element: " + students.element());

        // 5. remove() - Remove the head element
        System.out.println("Removed: " + students.remove());
        System.out.println("After remove(): " + students);

        // 6. poll() - Remove the head element
        System.out.println("Polled: " + students.poll());
        System.out.println("After poll(): " + students);

        // 7. size() - Count elements
        System.out.println("Size: " + students.size());

        // 8. contains() - Check whether an element exists
        System.out.println("Contains Priya: " + students.contains("Priya"));

        // 9. isEmpty() - Check whether Queue is empty
        System.out.println("Is Empty: " + students.isEmpty());

        // 10. iterator() - Traverse Queue
        System.out.println("Using Iterator:");
        var itr = students.iterator();

        while (itr.hasNext()) {
            System.out.println(itr.next());
        }

        // 11. for-each loop - Traverse Queue
        System.out.println("Using For-Each Loop:");

        for (String student : students) {
            System.out.println(student);
        }

        // 12. remove(Object) - Remove a specific element
        students.remove("Priya");
        System.out.println("After removing Priya: " + students);

        // 13. addAll() - Add another collection
        Queue<String> newStudents = new LinkedList<>();

        newStudents.add("Karan");
        newStudents.add("Sneha");

        students.addAll(newStudents);

        System.out.println("After addAll(): " + students);

        // 14. clear() - Remove all elements
        students.clear();

        System.out.println("After clear(): " + students);

        // 15. isEmpty() - Check again
        System.out.println("Is Empty Now: " + students.isEmpty());

        // 16. peek() on empty Queue
        System.out.println("Peek on Empty Queue: " + students.peek());

        // 17. poll() on empty Queue
        System.out.println("Poll on Empty Queue: " + students.poll());

        // CAUTION:
        // These throw exceptions when Queue is empty:
        // students.remove();
        // students.element();
    }
}
