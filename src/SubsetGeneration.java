import java.util.*;

public class SubsetGeneration {
    static List<List<Integer>> result = new ArrayList<>();
    public static void main(String[] args) {
        int[] arr = {1, 2, 3};
        List<Integer> current = new ArrayList<>();
        generate(arr, 0, current);
        System.out.println(result);
    }
    static void generate(int[] arr, int index, List<Integer> current) {
        result.add(new ArrayList<>(current));
        for (int i = index; i < arr.length; i++) {
            current.add(arr[i]);
            generate(arr, i + 1, current);
            current.remove(current.size() - 1);
        }
    }
}
