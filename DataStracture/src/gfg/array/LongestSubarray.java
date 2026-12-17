package gfg.array;

/**
 * @author lenovo
 * @version 1.0
 * Dsa
 * @since 12/16/2026
 */
public class LongestSubarray {
    static void main() {
        int[] arr = {2, 3, 4, -1, -2, 1, 5, 6, 3};
//        int result = longestSubarray(arr);
        int result = longestSubarraySlidingWindowApproach(arr);
        System.out.println("longestSubarray: " + result);
    }

    private static int longestSubarraySlidingWindowApproach(int[] arr) {
        int currentLength = 0;
        int maxLength = 0;
        for (int num : arr) {
            if (num >= 0) {
                currentLength++;
                maxLength = Math.max(currentLength, maxLength);
            } else {
                currentLength = 0;
            }
        }
        return maxLength;
    }

    private static int longestSubarray(int[] arr) {
        int maxLength = 0;
        for (int i = 0; i < arr.length; i++) {
            int length = 0;
            for (int j = i; j < arr.length; j++) {
                if (arr[j] < 0) {
                    break;
                }
                length++;
                maxLength = Math.max(length, maxLength);
            }
        }
        return maxLength;
    }
}
