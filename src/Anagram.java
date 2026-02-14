import java.util.Arrays;
import java.util.Scanner;

public class Anagram {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a word: ");
        String str = sc.nextLine();
        char[] arr = str.toCharArray();
        Arrays.sort(arr);
        String anagram = new StringBuilder(new String(arr)).reverse().toString();
        System.out.println("Anagram: " + anagram);
    }
}
