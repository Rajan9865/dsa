package gfg.string;

/**
 * @author lenovo
 * @version 1.0
 * Dsa
 * @since 12/15/2026
 */
public class ReverseString {
    static void main() {
        String str = "A&x#";
        String result = reverse(str);
        System.out.println(STR."reversed string is \{result}");
    }

    private static String reverse(String str) {
        char[] charArray = str.toCharArray();
        int left = 0;
        int right = str.length() - 1;
        while (left < right) {
            if (!Character.isLetter(charArray[left])) {
                left++;
            } else if (!Character.isLetter(charArray[right])) {
                right--;
            } else {
                char temp = charArray[left];
                charArray[left] = charArray[right];
                charArray[right] = temp;
                left++;
                right--;
            }
        }
        return new String(charArray);
    }
}
