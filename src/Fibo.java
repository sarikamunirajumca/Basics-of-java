import java.util.Scanner;

public class Fibo {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter number of terms: ");
        int n = in.nextInt();
        int p = 0;
        int i = 1;
        System.out.print(p + " " + i);
        for (int j = 2; j < n; j++) {
            int count = p + i;
            System.out.print(" " + count);
            p = i;
            i = count;
        }
        in.close();
    }
}
