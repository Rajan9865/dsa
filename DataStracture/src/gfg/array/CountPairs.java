package gfg.array;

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
        int[] arr = {1, 1, 2, 2, 3, 3};
        int target = 4;
//        int result = countPairs(arr, target);
        int result = countPairsUsinghashmap(arr, target);
        System.out.println("The result is: " + result);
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
