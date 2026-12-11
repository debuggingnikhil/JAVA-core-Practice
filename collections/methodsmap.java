
package collections;

import java.util.Map;
import java.util.HashMap;

public class methodsmap {
    public static void main(String[] args) {

        // 1. Creating a HashMap
        Map<Integer, String> employees = new HashMap<>();

        // 2. put() - Add key-value pairs
        employees.put(101, "Rahul");
        employees.put(102, "Amit");
        employees.put(103, "Priya");
        employees.put(104, "Nikhil");

        System.out.println("Original Map: " + employees);

        // 3. get() - Get value using key
        System.out.println("Employee 101: " + employees.get(101));

        // 4. containsKey() - Check whether key exists
        System.out.println("Is key 102 present? " +
                employees.containsKey(102));

        // 5. containsValue() - Check whether value exists
        System.out.println("Is Priya present? " +
                employees.containsValue("Priya"));

        // 6. size() - Total number of entries
        System.out.println("Total employees: " + employees.size());

        // 7. putIfAbsent() - Add only if key is not present
        employees.putIfAbsent(105, "Sneha");
        employees.putIfAbsent(101, "Arjun");

        System.out.println("After putIfAbsent: " + employees);

        // 8. getOrDefault() - Return default if key is absent
        System.out.println("Employee 106: " +
                employees.getOrDefault(106, "Not Found"));

        // 9. replace() - Update existing value
        employees.replace(102, "Amit Kumar");

        System.out.println("After replace: " + employees);

        // 10. remove() - Remove entry using key
        employees.remove(104);

        System.out.println("After remove: " + employees);

        // 11. keySet() - Print all keys
        System.out.println("\nEmployee IDs:");
        for (Integer id : employees.keySet()) {
            System.out.println(id);
        }

        // 12. values() - Print all values
        System.out.println("\nEmployee Names:");
        for (String name : employees.values()) {
            System.out.println(name);
        }

        // 13. entrySet() - Print keys and values together
        System.out.println("\nEmployee Details:");
        for (Map.Entry<Integer, String> entry : employees.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }

        // 14. forEach() - Another way to traverse Map
        System.out.println("\nUsing forEach:");
        employees.forEach((id, name) ->
                System.out.println(id + " : " + name));

        // 15. putAll() - Copy entries from another Map
        Map<Integer, String> newEmployees = new HashMap<>();
        newEmployees.put(106, "Karan");
        newEmployees.put(107, "Neha");

        employees.putAll(newEmployees);

        System.out.println("\nAfter putAll: " + employees);

        // 16. isEmpty() - Check whether Map is empty
        System.out.println("Is Map empty? " + employees.isEmpty());

        // 17. remove(key, value) - Remove only if both match
        employees.remove(106, "Karan");

        System.out.println("After conditional remove: " + employees);

        // 18. computeIfAbsent() - Add value if key is missing
        employees.computeIfAbsent(108, key -> "New Employee");

        System.out.println("After computeIfAbsent: " + employees);

        // 19. merge() - Update or insert a value
        employees.merge(101, " Updated", (oldValue, newValue) ->
                oldValue + newValue);

        System.out.println("After merge: " + employees);

        // 20. clear() - Remove all entries
        employees.clear();

        System.out.println("After clear: " + employees);
        System.out.println("Is Map empty now? " + employees.isEmpty());
    }
}

