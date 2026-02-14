import java.util.Scanner;

public class RemoveOccurrences {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a string: ");
        String str = sc.nextLine();
        System.out.println("Enter character to remove: ");
        char target = sc.next().charAt(0);
        String result = str.replace(String.valueOf(target), "");
        System.out.println("After removal: " + result);
    }
}
