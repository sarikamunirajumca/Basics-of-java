import java.util.*;

public class Frequency {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a string: ");
        String str = sc.nextLine();
        List<Character> list = new ArrayList<>();
        for (char c : str.toCharArray()) {
            list.add(c);
        }
        Set<Character> unique = new LinkedHashSet<>(list);
        for (char ch : unique) {
            int freq = Collections.frequency(list, ch);
            System.out.println(ch + " → " + freq);
        }
    }
}
