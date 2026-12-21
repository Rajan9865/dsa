package gfg.array;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/**
 * @author lenovo
 * @version 1.0
 * Dsa
 * @since 12/14/2026
 */
public class CountPairs {
    static void main() {
//        int[] arr = {-1, 1, 5, 5, 7};
//        int[] arr = {1, 1, 2, 2, 3, 3};
//        int[] arr = {7, 2, 5, 3};
        int[] arr = {2, 3, 5, 7};
        int target = 8;
//        int result = countPairs(arr, target);
//        int result = countPairsUsinghashmap(arr, target);
//        int result = countPairsNearToTarget(arr, target);
//        int result = countPairsNearToTargetUsingTwoPointer(arr, target);
//        int result = countPairsLessThanTarget(arr, target);
        int result = countPairsLessThanTargetUsingTwoPointer(arr, target);
        System.out.println("The result is: " + result);
    }

    private static int countPairsLessThanTargetUsingTwoPointer(int[] arr, int target) {
        int left = 0;
        int right = arr.length - 1;
        int count = 0;
        while (left < right) {
            int sum = arr[left] + arr[right];
            if (sum < target) {
                count += right - left;
                left++;
            } else {
                right--;
            }
        }
        return count;
    }

    private static int countPairsLessThanTarget(int[] arr, int target) {
        int count = 0;
        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] + arr[j] < target) {
                    count++;
                }
            }
        }
        return count;
    }

    private static int countPairsNearToTargetUsingTwoPointer(int[] arr, int target) {
        Arrays.sort(arr);
        int left = 0;
        int right = arr.length - 1;
        int count = 0;
        while (left < right) {
            int sum = arr[left] + arr[right];
            if (sum < target) {
                count += right - left;
                left++;
            } else {
                right--;
            }
        }
        return count;
    }

    private static int countPairsNearToTarget(int[] arr, int target) {
        int count = 0;
        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                int sum = arr[i] + arr[j];
                if (sum < target) {
                    count++;
                }
            }
        }
        return count;
    }

    private static int countPairsUsinghashmap(int[] arr, int target) {
        Map<Integer, Integer> map = new HashMap<>();
        int count = 0;
        for (int num : arr) {
            int complement = target - num;
            if (map.containsKey(complement)) {
                count += map.getOrDefault(complement, 0);
            }
            map.put(num, map.getOrDefault(num, 0) + 1);
//            int complement = target - num;
//            count += map.getOrDefault(complement, 0);
//            map.put(num, map.getOrDefault(num, 0) + 1);
        }
        return count;
    }

    private static int countPairs(int[] arr, int target) {
        int left = 0;
        int right = arr.length - 1;
        int count = 0;
        while (left < right) {
            int sum = arr[left] + arr[right];
            if (sum == target) {
                if (arr[left] == arr[right]) {
                    int n = right - left + 1;
                    count += (n * (n - 1)) / 2;
                    break;
                }
                int leftCount = 1;
                while (left + 1 < right &&
                        arr[left] == arr[left + 1]) {
                    leftCount++;
                    left++;
                }
                int rightCount = 1;
                while (right - 1 > left &&
                        arr[right] == arr[right - 1]) {
                    rightCount++;
                    right--;
                }
                count += leftCount * rightCount;
                left++;
                right--;
            } else if (sum < target) {
                left++;
            } else {
                right--;
            }
        }
        return count;

    }
}
