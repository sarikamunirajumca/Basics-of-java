import java.util.Scanner;

public class Student {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Name: ");
        String name = sc.nextLine();
        System.out.println("Enter the Age: ");
        String age = sc.nextLine();
        System.out.println("Name : " +name);
        System.out.println("Age : " +age);
    }
}
