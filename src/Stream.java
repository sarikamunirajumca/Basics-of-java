import java.util.Arrays;
import java.util.List;

public class Stream {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(5, 1, 3, 2, 4);

        list.stream()
                .sorted()
                .forEach(System.out::println);
    }
}
