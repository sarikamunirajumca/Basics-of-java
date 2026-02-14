public class Swap {
    public static void main(String[] args) {
        int a = 10;
        int b = 5;
        int t = 0;
        System.out.println("Before swap");
        System.out.println(a);
        System.out.println(b);
        t = a;
        a = b;
        b = t;
        System.out.println("After swap");
        System.out.println(a);
        System.out.println(b);
    }
}
