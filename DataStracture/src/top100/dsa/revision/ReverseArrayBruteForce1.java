package top100.dsa.revision;

import java.util.Arrays;

/**
 * @author Rajan kumar
 * @version 1.0
 * Dsa
 * @since 12/9/2026
 */
public class ReverseArrayBruteForce1 {
    static void main() {
        int[] arr = {10, 20, 30, 40, 50, 60, 70, 80, 90, 100};
        System.out.println("Original Array: " + Arrays.toString(arr));
        reverseArray(arr);
    }

    private static void reverseArray(int[] arr) {
        int[] result = new int[arr.length];
        int index = 0;
        for (int i = arr.length - 1; i >= 0; i--) {
            result[index++] = arr[i];
        }
        System.out.println("Reversed Array: " + Arrays.toString(result));
    }

}
