import java.util.*;

public class SubsetCheck {
    public static void main(String[] args) {
        Integer[] arr1 = {1, 2, 3};
        Integer[] arr2 = {1, 2, 3, 4, 5};
        Set<Integer> set1 = new HashSet<>(Arrays.asList(arr1));
        Set<Integer> set2 = new HashSet<>(Arrays.asList(arr2));
        if (set2.containsAll(set1)) {
            System.out.println("arr1 is a subset of arr2");
        } else {
            System.out.println("arr1 is NOT a subset of arr2");
        }
    }
}
