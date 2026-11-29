public class q1 {

    static void arithmeticException() {
        try {
            int x = 10 / 0;
        } catch (ArithmeticException e) {
            System.out.println("ArithmeticException: " + e.getMessage());
        }
    }

    static void nullPointerException() {
        try {
            String s = null;
            System.out.println(s.length());
        } catch (NullPointerException e) {
            System.out.println("NullPointerException: " + e.getMessage());
        }
    }

    static void arrayException() {
        try {
            int[] arr = {10, 20, 30};
            System.out.println(arr[5]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("ArrayIndexOutOfBoundsException: "
                    + e.getMessage());
        }
    }

    static void numberFormatException() {
        try {
            int n = Integer.parseInt("abc");
        } catch (NumberFormatException e) {
            System.out.println("NumberFormatException: "
                    + e.getMessage());
        }
    }

    public static void main(String[] args) {

        System.out.println("Exception Demonstration\n");

        arithmeticException();
        nullPointerException();
        arrayException();
        numberFormatException();
    }
}