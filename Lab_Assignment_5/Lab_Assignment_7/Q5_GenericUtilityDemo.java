import java.util.Objects;
import java.util.Optional;

class GenericUtils {

    // 1. isEqual(T a, T b) — checks whether two objects are equal
    public static <T> boolean isEqual(T a, T b) {
        return Objects.equals(a, b);
    }

    // 2. getDefault(Optional<T> value, T defaultValue) — returns the contained value or a default
    public static <T> T getDefault(Optional<T> value, T defaultValue) {
        if (value == null) {
            return defaultValue;
        }
        return value.orElse(defaultValue);
    }

    // 3. max(T a, T b) — returns the larger of two comparable objects
    public static <T extends Comparable<T>> T max(T a, T b) {
        if (a == null && b == null) {
            throw new IllegalArgumentException("Both arguments cannot be null.");
        }
        if (a == null) return b;
        if (b == null) return a;
        return (a.compareTo(b) >= 0) ? a : b;
    }

    // 4. isNull(Object obj) — checks whether an object is null using the Objects class
    public static boolean isNull(Object obj) {
        return Objects.isNull(obj);
    }
}

public class Q5_GenericUtilityDemo {
    public static void main(String[] args) {
        // 1. Demonstrate isEqual() with Strings and Integers
        System.out.println("--- 1. isEqual() ---");
        System.out.println("isEqual(\"Java\", \"Java\"): " + GenericUtils.isEqual("Java", "Java"));
        System.out.println("isEqual(100, 200): " + GenericUtils.isEqual(100, 200));
        System.out.println("isEqual(null, null): " + GenericUtils.isEqual(null, null));

        // 2. Demonstrate getDefault() with Optional<String> and Optional<Integer>
        System.out.println("\n--- 2. getDefault() ---");
        Optional<String> presentStr = Optional.of("Custom Theme");
        Optional<String> emptyStr = Optional.empty();
        System.out.println("Present Optional<String>: " + GenericUtils.getDefault(presentStr, "Default Theme"));
        System.out.println("Empty Optional<String>: " + GenericUtils.getDefault(emptyStr, "Default Theme"));
        System.out.println("Empty Optional<Integer>: " + GenericUtils.getDefault(Optional.empty(), 42));

        // 3. Demonstrate max() with Integers, Doubles, and Strings
        System.out.println("\n--- 3. max() ---");
        System.out.println("max(45, 72): " + GenericUtils.max(45, 72));
        System.out.println("max(19.85, 19.82): " + GenericUtils.max(19.85, 19.82));
        System.out.println("max(\"Apple\", \"Banana\"): " + GenericUtils.max("Apple", "Banana"));

        // 4. Demonstrate isNull() with null and non-null objects
        System.out.println("\n--- 4. isNull() ---");
        String nullString = null;
        Integer validInt = 10;
        System.out.println("isNull(nullString): " + GenericUtils.isNull(nullString));
        System.out.println("isNull(validInt): " + GenericUtils.isNull(validInt));
    }
}
