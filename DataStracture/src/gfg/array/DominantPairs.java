package gfg.array;

import java.util.Arrays;

/**
 * @author lenovo
 * @version 1.0
 * Dsa
 * @since 12/14/2026
 */
public class DominantPairs {
    static void main(String[] args) {
        int[] arr = {10, 2, 2, 1};
//        int[] arr = {10, 8, 2, 1, 1, 2};
//        int result = dominantPairs(arr);
        int result = dominantPairsUsingTwoPointer(arr);
        System.out.println("result = " + result);
    }

    private static int dominantPairsUsingTwoPointer(int[] arr) {
        int mid = arr.length / 2;
        Arrays.sort(arr, 0, mid);
        Arrays.sort(arr, mid, arr.length);
        int count = 0;
        int right = mid;
        for (int left = 0; left < mid; left++) {
            while (right < arr.length && arr[left] >= 5 * arr[right]) {
                right++;
            }
            count += right - mid;
        }
        return count;
    }

    private static int dominantPairs(int[] arr) {
        int mid = arr.length / 2;
        int count = 0;
        for (int i = 0; i < mid; i++) {
            for (int j = mid; j < arr.length; j++) {
                if (arr[i] >= 5 * arr[j]) {
                    count++;
                }
            }
        }
        return count;
    }
}
