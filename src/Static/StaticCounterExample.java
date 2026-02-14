package Static;

import java.util.Scanner;

class Student {
    Scanner sc = new Scanner(System.in);
    String name = sc.nextLine();
    static int count = 0;
    void Count(String name) {
        this.name = name;
        count++;
    }
    void display() {
        System.out.println("Name: " + name);
    }
}
public class StaticCounterExample {
    public static void main(String[] args) {
        Student s1 = new Student();
        Student s2 = new Student();
        Student s3 = new Student();
        s1.display();
        s2.display();
        s3.display();
        System.out.println("Total number of students created: " + Student.count);
    }
}