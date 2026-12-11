package util;

public class Util {
    /**
     * Converts the first letter of each word to uppercase and the rest to lowercase.
     * @param str The string to convert to title case
     * @return Returns the string in title case
     */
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