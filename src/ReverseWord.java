import java.util.Scanner;

public class ReverseWord {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a sentence: ");
        String str = sc.nextLine();
        String[] words = str.split("\\s+");
        StringBuilder result = new StringBuilder();
        for (String word : words) {
            StringBuilder rev = new StringBuilder(word);
            result.append(rev.reverse()).append(" ");
        }
        System.out.println("Reversed each word: " + result.toString().trim());
    }
}

