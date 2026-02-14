public class CheckNumeric {
    public static void main(String[] args) {
        String str = "12345";

        if (str.matches("\\d+")) {
            System.out.println("Numeric");
        } else {
            System.out.println("Not numeric");
        }
    }
}
