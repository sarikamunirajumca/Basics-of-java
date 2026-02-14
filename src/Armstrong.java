public class Armstrong {

    public static boolean isArmstrong(int num) {
        int original = num;
        int sum = 0;
        int digits = String.valueOf(num).length();
        while (num > 0) {
            int rem = num % 10;
            sum += Math.pow(rem, digits);
            num /= 10;
        }
        return sum == original;
    }
    public static void main(String[] args) {
        int n = 153;
        if (isArmstrong(n))
            System.out.println(n + " is an Armstrong Number");
        else
            System.out.println(n + " is NOT an Armstrong Number");
    }
}
