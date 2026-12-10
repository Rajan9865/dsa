package top100.dsa.string;

/**
 * @author lenovo
 * @version 1.0
 * Dsa
 * @since 12/10/2026
 */
public class IspalindromeOnlyString {
    static void main() {
        String str1 = "madam";
        System.out.println("palindrome: " + palindromeCheck(str1));
    }

    private static boolean palindromeCheck(String str1) {
        int left = 0;
        int right = str1.length() - 1;
        while (left < right) {
            if (str1.charAt(left) != str1.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
}
