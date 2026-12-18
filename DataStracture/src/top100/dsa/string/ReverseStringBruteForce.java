package top100.dsa.string;

/**
 * @author lenovo
 * @version 1.0
 * Dsa
 * @since 12/9/2026
 */
public class ReverseStringBruteForce {
    static void main() {
        String str = "hello";
        System.out.println("orignal string " + str);
        System.out.println("reverse string:" + reverseString(str));
    }

    private static String reverseString(String str) {
        StringBuilder stringBuilder = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i = charArray.length - 1; i >= 0; i--) {
            stringBuilder.append(charArray[i]);
        }
        return stringBuilder.toString();
    }
}
