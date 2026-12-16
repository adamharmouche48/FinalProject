package org.example;


public class Util {

    /**
     * Converts each word in a string to Title Case (e.g., "yi wang" -> "Yi Wang").
     * Assumes words are separated by a single space.
     */
    public static String toTitleCase(String str) {
        if (str == null || str.isEmpty()) {
            return str;
        }

        String[] words = str.split(" ");
        String result = "";

        for (int i = 0; i < words.length; i++) {
            String word = words[i];
            if (!word.isEmpty()) {
                String firstLetter = word.substring(0, 1).toUpperCase();
                String restOfWord = word.substring(1).toLowerCase();
                result += firstLetter + restOfWord;
            }

            if (i < words.length - 1) {
                result += " ";
            }
        }

        return result;
    }
}

