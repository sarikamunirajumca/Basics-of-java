import java.util.*;

public class Sort {
    public static void main(String[] args) {
        HashMap<String, Integer> map = new HashMap<>();
        map.put("banana", 3);
        map.put("apple", 5);
        map.put("cherry", 2);
        TreeMap<String, Integer> sortedMap = new TreeMap<>(map);
        System.out.println("Sorted Map by Keys:");
        for (Map.Entry<String, Integer> entry : sortedMap.entrySet()) {
            System.out.println(entry.getKey() + " = " + entry.getValue());
        }
    }
}