package gfg.array;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/**
 * @author lenovo
 * @version 1.0
 * Dsa
 * @since 12/14/2026
 */
public class Find4Numbers {
    static void main() {
        int[] arr = {1, 5, 1, 0, 6, 0};
        int x = 7;
//        boolean result = find4Numbers(arr, x);
        boolean result = find4NumbersUsingHashset(arr, x);
        System.out.println("result:" + result);
    }

    private static boolean find4NumbersUsingHashset(int[] arr, int x) {
        Set<Integer> set = new HashSet<>();
        for (int i = 1; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                int currentSum = arr[i] + arr[j];
                int requiredSum = x - currentSum;
                if (set.contains(requiredSum)) {
                    return true;
                }
            }
            for (int k = 0; k < i; k++) {
                int sum = arr[i] + arr[k];
                set.add(sum);
            }
        }
        return false;
    }

    private static boolean find4Numbers(int[] arr, int x) {
        Arrays.sort(arr);
        int n = arr.length;
        for (int i = 0; i < n - 3; i++) {
            for (int j = i + 1; j < n - 2; j++) {
                int left = j + 1;
                int right = n - 1;
                while (left < right) {
                    long sum = arr[i] + arr[j] + arr[left] + arr[right];
                    if (sum == x) {
                        return true;
                    }
                    if (sum < x) {
                        left++;
                    } else {
                        right--;
                    }
                }
            }
        }
        return false;
    }
}
