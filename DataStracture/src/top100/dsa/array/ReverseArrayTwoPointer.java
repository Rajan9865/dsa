package top100.dsa.array;

import java.util.Arrays;

/**
 * @author lenovo
 * @version 1.0
 * Dsa
 * @since 12/9/2026
 */
public class ReverseArrayTwoPointer {
    static void main() {
        int[] arr = {1, 2, 3, 4, 5};
        System.out.println(STR."orignal array :\{Arrays.toString(arr)}");
        int[] result = reverseArray(arr);
        System.out.println(STR."Reversed Array: \{Arrays.toString(result)}");
    }

    private static int[] reverseArray(int[] arr) {
        int start = 0;
        int end = arr.length - 1;
        while (start < end) {
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            start++;
            end--;
        }
        return arr;
    }
}
