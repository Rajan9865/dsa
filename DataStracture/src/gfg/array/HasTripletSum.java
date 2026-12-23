package gfg.array;

import java.util.Arrays;

/**
 * @author lenovo
 * @version 1.0
 * Dsa
 * @since 12/22/2026
 */
public class HasTripletSum {
    static void main() {
        int[] arr = {1, 4, 45, 6, 10, 8};
        int target = 13;
//        boolean result = hasTripletSum(arr, target);
        boolean result = hasTripletSumUsingTwoPointerApproach(arr, target);
        System.out.println(" triplet sum is " + result);
    }

    private static boolean hasTripletSumUsingTwoPointerApproach(int[] arr, int target) {
        Arrays.sort(arr);
        for (int i = 0; i < arr.length - 2; i++) {
            int left = i + 1;
            int right = arr.length - 1;
            while (left < right) {
                int sum = arr[i] + arr[left] + arr[right];
                if (sum == target) {
                    return true;
                } else if (sum < target) {
                    left++;
                } else {
                    right--;
                }
            }
        }
        return false;
    }

    private static boolean hasTripletSum(int[] arr, int target) {
        for (int i = 0; i < arr.length - 2; i++) {
            for (int j = i + 1; j < arr.length - 1; j++) {
                for (int k = j + 1; k < arr.length; k++) {
                    int sum = arr[i] + arr[j] + arr[k];
                    if (sum == target) return true;
                }
            }
        }
        return false;
    }
}
