package Utility;

public class CapitalString {

    // Method to capitalize the first letter of a string
    public static String capitalizeFirstLetter(String str) {
        if (str == null || str.isEmpty()) {
            return str;
        }

        return str.substring(0,1).toUpperCase() + str.substring(1).toLowerCase();
    }
}
