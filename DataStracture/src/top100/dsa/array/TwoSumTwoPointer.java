package top100.dsa.array;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/**
 * @author Rajan kumar
 * @version 1.0
 * Dsa
 * @since 12/10/2026
 */
public class TwoSumTwoPointer {
    static void main() {
        int[] arr = {2, 7, 11, 15};
        int target = 9;
//        int[] result = twosum(arr, target);
        int[] result = twoSumUsinghashmap(arr, target);
        System.out.println(STR."Result :\{Arrays.toString(result)}");
    }

    private static int[] twoSumUsinghashmap(int[] number, int target) {
        Map<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < number.length; i++) {
            int complement = target - number[i];
            if (map.containsKey(complement)) {
                return new int[]{map.get(complement) + 1, i + 1};
            }
            map.put(number[i], i);
        }
        return new int[]{-1, -1};
    }

    private static int[] twosum(int[] number, int target) {
        int left = 0;
        int right = number.length - 1;
        while (left < right) {
            int sum = number[left] + number[right];
            if (sum == target) {
                return new int[]{left + 1, right + 1};
            } else if (sum < target) {
                left++;
            } else {
                right--;
            }
        }
        return new int[]{-1, -1};
    }
}
