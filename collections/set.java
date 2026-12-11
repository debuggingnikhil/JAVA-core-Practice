package collections;

import java.util.Set;
import java.util.HashSet;

public class set {
    public static void main(String args[]){
     Set<Integer>numbers=new HashSet<>();
     numbers.add(10);
     numbers.add(20);
        numbers.add(30);
        System.out.println(numbers);
        System.out.println(numbers.contains(20));
        numbers.remove(30);
        System.out.println(numbers.size());
    }

}
