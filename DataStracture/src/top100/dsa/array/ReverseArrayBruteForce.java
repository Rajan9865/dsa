package top100.dsa.array;

import java.util.Arrays;

/**
 * @author lenovo
 * @version 1.0
 * Dsa
 * @since 12/9/2026
 */
public class ReverseArrayBruteForce {
    static void main() {
        int[] arr = {1, 2, 3, 4, 5};
        System.out.println("original: " + Arrays.toString(arr));
        reverseArray(arr);

    }

    private static void reverseArray(int[] arr) {
        int[] result = new int[arr.length];
        int j = 0;
        for (int i = arr.length - 1; i >= 0; i--) {
            result[j++] = arr[i];
        }
        System.out.println(STR."reversed: \{Arrays.toString(result)}");
    }
}
