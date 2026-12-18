package top100.dsa.string;

import java.util.stream.Collectors;
import java.util.stream.IntStream;

/**
 * @author Rajan kumar
 * @version 1.0
 * Dsa
 * @since 12/9/2026
 */
public class ReverseArrayTwoPointer {
    static void main() {
//        String str = "i am java backend developer";
        String str = "hello";
        System.out.println("orignal string " + str);
        System.out.println("reverse string " + reverseString(str));
        String str1 = "hello";
        System.out.println("orignal string " + str1);
        System.out.println("reverse string " + reverseUsingjava8(str1));
        System.out.println("reverse string " + reverseUsingjava82nd(str1));

    }

    private static String reverseUsingjava82nd(String str1) {
        return IntStream.range(0, str1.length())
                .map(i -> str1.length() - 1 - i)
                .mapToObj(str1::charAt)
                .map(String::valueOf)
                .collect(Collectors.joining());
    }

    private static String reverseUsingjava8(String str1) {
        return new StringBuilder(str1).reverse().toString();
    }

    private static String reverseString(String str) {
        char[] charArray = str.toCharArray();
        int start = 0;
        int end = charArray.length - 1;
        while (start < end) {
            char temp = charArray[start];
            charArray[start] = charArray[end];
            charArray[end] = temp;
            start++;
            end--;
        }
        return String.valueOf(charArray);
    }
}
