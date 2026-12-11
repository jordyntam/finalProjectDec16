package util;

public class Util {
    public static String toTitleCase(String str) {
        if (str == null) {
            return null;
        }
        String[] words  = str.split(" ");
        String result = "";

        for (String word : words) {
            if (!word.isEmpty()) {
                result += word.substring(0, 1).toUpperCase();
                result += word.substring(1).toLowerCase();
                result += " ";
            }
        }
        return result.trim();
    }
}