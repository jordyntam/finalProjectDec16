package util;

public class Util {
    public static String toTitleCase(String str) {
        if (str == null) {
            return null;
        }
        String[] words  = str.split(" ");
        String result = "";

        for (int i  = 0; i < words.length; i++) {
            if (!words[i].isEmpty()) {
                result += words[i].substring(0, 1).toUpperCase();
                result += words[i].substring(1).toLowerCase();
                result += " ";
            }
        }
        return result.trim();
    }
}