package collections;

import java.util.HashSet;
import java.util.Set;

public class hashset {
    public static void main(String args[]) {
        Set<String> roles = new HashSet<>();
        roles.add("admin");
        roles.add("user");
        roles.add("admin");
        for (String role : roles) {
            System.out.println(role);
        }
    }

}
