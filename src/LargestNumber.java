import java.util.Scanner;

public class LargestNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter how many numbers: ");
        int n = sc.nextInt();
        int largest;
        System.out.print("Enter number 1: ");
        largest = sc.nextInt();
        for (int i = 2; i <= n; i++) {
            System.out.print("Enter number " + i + ": ");
            int num = sc.nextInt();
            if (num > largest) {
                largest = num;
            }
        }
        System.out.println("The largest number is: " + largest);
    }
}