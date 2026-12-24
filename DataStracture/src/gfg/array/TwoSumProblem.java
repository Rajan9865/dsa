package gfg.array;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/**
 * @author lenovo
 * @version 1.0
 * Dsa
 * @since 12/16/2026
 */
public class TwoSumProblem {
    static void main() {
        int[] arr = {2, 7, 11, 15};
        int target = 9;
//        ArrayList<Integer> result = twoSum(arr, target);
//        ArrayList<Integer> result = twoSumUsingTwoPointer(arr, target);
        ArrayList<Integer> result = twoSumUsingHashMap(arr, target);
        System.out.println("twoSum: " + result);
    }

    private static ArrayList<Integer> twoSumUsingHashMap(int[] arr, int target) {
        Map<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < arr.length; i++) {
            int complement = target - arr[i];
            if (map.containsKey(complement)) {
                return new ArrayList<>(Arrays.asList(map.get(complement) + 1, i + 1));
            }
            map.put(arr[i], i);
        }
        return new ArrayList<>(Arrays.asList(-1, -1));
    }

    private static ArrayList<Integer> twoSumUsingTwoPointer(int[] arr, int target) {
        int left = 0;
        int right = arr.length - 1;
        while (left < right) {
            int sum = arr[left] + arr[right];
            if (sum == target) {
                return new ArrayList<>(Arrays.asList(left + 1, right + 1));
            } else if (sum < target) {
                left++;
            } else {
                right--;
            }
        }
        return new ArrayList<>(Arrays.asList(-1, -1));
    }

    private static ArrayList<Integer> twoSum(int[] arr, int target) {
        for (int i = 0; i <= arr.length; i++) {
            for (int j = i + 1; j <= arr.length; j++) {
                if (arr[i] + arr[j] == target) {
                    return new ArrayList<>(Arrays.asList(i + 1, j + 1));
                }
            }
        }
        return new ArrayList<>(Arrays.asList(-1, -1));
    }
}
