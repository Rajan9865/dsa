package gfg.string;

import java.util.ArrayList;
import java.util.List;

/**
 * @author lenovo
 * @version 1.0
 * Dsa
 * @since 12/15/2026
 */
public class ExtractIntegerWords {
    static void main() {
        String str = "abc123def45";
        List<String> result = extractIntegerWords(str);
        System.out.println("Result: " + result);
    }

    private static List<String> extractIntegerWords(String str) {
        List<String> result = new ArrayList<>();
        StringBuilder stringBuilder = new StringBuilder();
        for (char c : str.toCharArray()) {
            if (Character.isDigit(c)) {
                stringBuilder.append(c);
            } else {
                if (stringBuilder.length() > 0) {
                    result.add(stringBuilder.toString());
                }
                stringBuilder.setLength(0);
            }
        }
        if (stringBuilder.length() > 0) {
            result.add(stringBuilder.toString());
        }
        return result;
    }
}
