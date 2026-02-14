import java.util.Arrays;
import java.util.List;

public class FindMax {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(5, 1, 3, 9, 2);
        int max = list.stream()
                .max(Integer::compare)
                .get();
        System.out.println("Max = " + max);
    }
}
