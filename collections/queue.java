package collections;

import java.util.Queue;
import java.util.LinkedList;

public class queue {
    public static void main(String args[]) {
        Queue<Integer> queue = new LinkedList<>();
        queue.add(100);
        queue.add(220);
        queue.add(41);
        System.out.println(queue);
    }

}
