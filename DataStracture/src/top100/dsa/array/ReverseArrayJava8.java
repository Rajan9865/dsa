package top100.dsa.array;

import java.util.Arrays;
import java.util.stream.IntStream;

/**
 * @author lenovo
 * @version 1.0
 * Dsa
 * @since 12/9/2026
 */
public class ReverseArrayJava8 {
    static void main() {
        int[] arr = {1, 2, 3, 4, 5};
        System.out.println("original: " + Arrays.toString(arr));
        int[] result = reverseArray(arr);
        System.out.println("reversed: " + Arrays.toString(result));
    }

    private static int[] reverseArray(int[] arr) {
        return IntStream.range(0, arr.length).map(i -> arr[arr.length - i - 1]).toArray();
    }
}
