package gfg.array;

import java.util.ArrayList;
import java.util.Arrays;

/**
 * @author lenovo
 * @version 1.0
 * Dsa
 * @since 12/11/2026
 */
public class RemoveDuplicates {
    static void main() {
        int[] arr = {2, 2, 3, 3, 3, 4, 4, 5, 5, 6};
        System.out.println("original: " + Arrays.toString(arr));
        ArrayList<Integer> result = removeduplicate(arr);
        System.out.println(Arrays.toString(result.toArray()));
        System.out.println(removeduplicate1(arr));
    }

    private static int removeduplicate1(int[] number) {
        if (number != null && number.length == 0)
            return 0;
        int k = 1;
        for (int i = 0; i < number.length; i++) {
            if (number[i] != number[k - 1]) {
                number[k] = number[i];
                k++;
            }
        }
        return k;
    }

    private static ArrayList<Integer> removeduplicate(int[] number) {
        ArrayList<Integer> result = new ArrayList<>();
        if (number == null || number.length == 0)
            return result;
        result.add(number[0]);
        for (int i = 1; i < number.length; i++) {
            if (number[i] != number[i - 1]) {
                result.add(number[i]);
            }
        }
        return result;
    }
}
