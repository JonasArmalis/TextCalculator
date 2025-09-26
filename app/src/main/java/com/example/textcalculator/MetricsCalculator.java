package com.example.textcalculator;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class MetricsCalculator {

    private MetricsCalculator() { }

    //Skaiciuojam sakinius su regex

    private static final Pattern SENTENCE_DOT_PATTERN =
            Pattern.compile("(?<!\\.)[.!?](?!\\.)(?=\\s|$)");

    public static int countSentencesRegex(String text) {
        if (text == null || text.isEmpty()) return 0;
        Matcher m = SENTENCE_DOT_PATTERN.matcher(text);
        int count = 0;
        while (m.find()) count++;
        return count;
    }

    // Skaiciuojam zodzius be regex
    public static int countWordsNoRegex(String text) {
        if (text == null || text.isEmpty()) return 0;

        int count = 0;
        StringBuilder token = new StringBuilder();

        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            boolean isSeparator = !Character.isLetterOrDigit(c);

            if (!isSeparator) {
                token.append(c);
            }

            if (isSeparator || i == text.length() - 1) {
                if (token.length() > 0) {
                    boolean hasLetter = false;
                    for (int j = 0; j < token.length(); j++) {
                        if (Character.isLetter(token.charAt(j))) {
                            hasLetter = true;
                            break;
                        }
                    }
                    if (hasLetter) {
                        count++;
                    }
                    token.setLength(0);
                }
            }
        }
        return count;
    }


    // Skaiciuojam skyrybos zenklus be regex
    public static int countPunctuationsNoRegex(String text) {
        if (text == null) return 0;
        int count = 0;
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if (c == ',' || c == '.') {
                count++;
            }
        }
        return count;
    }

    // Skaiciuojam sveikus ir desimtainius skaic (su . arba ,) naudojant regex
    private static final Pattern NUMBER_PATTERN =
            Pattern.compile("\\b\\d+(?:[.,]\\d+)?\\b");

    public static int countNumbersRegex(String text) {
        if (text == null || text.isEmpty()) return 0;
        Matcher m = NUMBER_PATTERN.matcher(text);
        int count = 0;
        while (m.find()) count++;
        return count;
    }
}
