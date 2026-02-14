import java.util.*;
public class RemoveDuplicates {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(1, 2, 2, 3, 4, 4, 5);
        Set<Integer> set = new HashSet<>(list);
        System.out.println("After removing duplicates: " + set);
    }
}
