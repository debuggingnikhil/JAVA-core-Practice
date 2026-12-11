package collections;

import java.util.Queue;
import java.util.LinkedList;
import java.util.PriorityQueue;

public class priorityqueue {
    public static void main(String args[]) {

        Queue<Integer> queue = new PriorityQueue<>();

        queue.add(100);
        queue.add(220);
        queue.add(41);

        System.out.println(queue);
        System.out.println("Smallest: " + queue.peek());
    }
}
