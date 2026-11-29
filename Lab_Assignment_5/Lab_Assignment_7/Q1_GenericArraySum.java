public class Q1_GenericArraySum {

    public static <T extends Number> double calculateSum(T[] array) {
        if (array == null) {
            throw new IllegalArgumentException("Input array cannot be null.");
        }
        double sum = 0.0;
        for (T element : array) {
            if (element != null) {
                sum += element.doubleValue();
            }
        }
        return sum;
    }

    public static void main(String[] args) {
        Integer[] intArray = {10, 20, 30, 40, 50};
        Float[] floatArray = {1.5f, 2.5f, 3.0f, 4.25f};
        Double[] doubleArray = {12.34, 56.78, 90.12};

        System.out.println("Sum of Integer array: " + calculateSum(intArray));
        System.out.println("Sum of Float array: " + calculateSum(floatArray));
        System.out.println("Sum of Double array: " + calculateSum(doubleArray));
    }
}
