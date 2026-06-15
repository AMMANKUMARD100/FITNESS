package utils;

/**
 * Utility class for input validation
 */
public class ValidateUtil {

    public static boolean isValidUsername(String username) {
        if (username == null || username.trim().isEmpty()) return false;
        return username.length() >= 3 && username.length() <= 20 && username.matches("^[a-zA-Z0-9_]+$");
    }

    public static boolean isValidPassword(String password) {
        if (password == null || password.length() < 6) return false;
        return password.length() <= 50;
    }

    public static boolean isValidFullName(String name) {
        if (name == null || name.trim().isEmpty()) return false;
        return name.length() >= 2 && name.length() <= 50 && name.matches("^[a-zA-Z\\s]+$");
    }

    public static boolean isValidAge(String age) {
        try {
            int a = Integer.parseInt(age);
            return a >= 13 && a <= 120;
        } catch (Exception e) {
            return false;
        }
    }

    public static boolean isValidWeight(String weight) {
        try {
            double w = Double.parseDouble(weight);
            return w > 20 && w < 500;
        } catch (Exception e) {
            return false;
        }
    }

    public static boolean isValidHeight(String height) {
        try {
            double h = Double.parseDouble(height);
            return h > 100 && h < 300;
        } catch (Exception e) {
            return false;
        }
    }

    public static boolean isValidCalories(String calories) {
        try {
            double c = Double.parseDouble(calories);
            return c > 0 && c < 10000;
        } catch (Exception e) {
            return false;
        }
    }

    public static boolean isValidDuration(String duration) {
        try {
            int d = Integer.parseInt(duration);
            return d > 0 && d < 1440;
        } catch (Exception e) {
            return false;
        }
    }

    public static String getErrorMessage(String field) {
        return switch (field) {
            case "username" -> "Username must be 3-20 characters (letters, numbers, underscore only)";
            case "password" -> "Password must be at least 6 characters";
            case "fullName" -> "Full name must be 2-50 characters (letters only)";
            case "age" -> "Age must be between 13 and 120";
            case "weight" -> "Weight must be between 20 and 500 kg";
            case "height" -> "Height must be between 100 and 300 cm";
            case "calories" -> "Calories must be between 0 and 10000";
            case "duration" -> "Duration must be between 1 and 1440 minutes";
            default -> "Invalid input";
        };
    }
}
