package gfg.array;

import java.util.Arrays;

/**
 * @author lenovo
 * @version 1.0
 * Dsa
 * @since 12/23/2026
 */
public class FindTriplets {
    static void main() {
        int[] arr = {0, -1, 2, -3, 1};
//        boolean result = findTriplets(arr);
        boolean result = findTripletsUsingTwoPointerApproach(arr);
        System.out.println("the result is:" + result);
    }

    private static boolean findTripletsUsingTwoPointerApproach(int[] arr) {
        Arrays.sort(arr);
        int n = arr.length;
        for (int i = 0; i < n - 2; i++) {
            int left = i + 1;
            int right = n - 1;
            while (left < right) {
                int sum = arr[i] + arr[left] + arr[right];
                if (sum == 0) {
                    return true;
                } else if (sum < 0) {
                    left++;
                } else {
                    right--;
                }
            }
        }
        return false;
    }

    private static boolean findTriplets(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                for (int k = j + 1; k < arr.length; k++) {
                    int sum = arr[i] + arr[j] + arr[k];
                    if (sum == sum) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
