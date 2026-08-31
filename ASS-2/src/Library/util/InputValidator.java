package library.util;

public class InputValidator {
    
    public static boolean isValidResourceId(int id) {
        return id > 0;
    }

    public static boolean isValidFineDays(int days) {
        return days >= 0;
    }
}