import java.util.*;

public class SortHashMapByValue {
    public static void main(String[] args) {
        HashMap<String, Integer> map = new HashMap<>();
        map.put("banana", 3);
        map.put("apple", 5);
        map.put("cherry", 2);
        map.entrySet()
                .stream()
                .sorted(Map.Entry.comparingByValue())
                .forEach(e ->
                        System.out.println(e.getKey() + " = " + e.getValue())
                );
    }
}
