public class MissingNumber {
    public static int missingNumber(int[] num) {
        int xor = 0;
        int n = 5;
        for (int i = 0; i <= n; i++) {
            xor ^= i;
        }
        for (int num1 : num) {
            xor ^= num1;
        }
        return xor;
    }
    public static void main(String[] args) {
        int[] num = {1, 2, 4, 5};
        System.out.println("Missing Number = " + missingNumber(num));
    }
}
