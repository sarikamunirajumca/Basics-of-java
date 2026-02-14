import java.util.Arrays;

public class KLargest {
    public static void main(String[] args) {
        int[] arr = {5, 9, 1, 3, 7, 2, 8};
        int k = 3;
        Arrays.sort(arr);
        System.out.println("K largest elements:");
        for (int i = arr.length - 1; i >= arr.length - k; i--) {
            System.out.print(arr[i] + " ");
        }
    }
}
