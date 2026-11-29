public class q2 {

    static void method3() {
        int x = 10 / 0;
    }

    static void method2() {

        try {
            method3();
        } catch (NullPointerException e) {
            System.out.println("method2 handled NullPointerException");
        }
    }

    static void method1() {

        try {
            method2();
        } catch (ArithmeticException e) {
            System.out.println(
                    "method1 handled propagated ArithmeticException");
        }
    }

    public static void main(String[] args) {

        try {

            try {
                int[] arr = {1, 2, 3};
                System.out.println(arr[5]);

            } catch (ArrayIndexOutOfBoundsException e) {
                System.out.println(
                        "Inner catch: Invalid array index");
            }

            method1();

        } catch (Exception e) {
            System.out.println("Outer catch: " + e.getClass().getSimpleName());
        }

        System.out.println("Program continues...");
    }
}