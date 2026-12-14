package dailypractise;

import java.util.HashMap;

/**
 * @author lenovo
 * @version 1.0
 * Dsa
 * @since 12/14/2026
 */
public class CountPairs {
    static void main() {
        int[] arr = {1, 1, 2, 2, 3, 3};
//        int[] arr = {1, 1, 1, 1};
        int target = 4;
//        int result = countPairs(arr, target);
        int result = countPairs1(arr, target);
        System.out.println("The result is: " + result);
    }

    private static int countPairs1(int[] arr, int target) {
        HashMap<Integer, Integer> map = new HashMap<>();
        int count = 0;
        for (int num : arr) {
            int complement = target - num;
            if (map.containsKey(complement)) {
                count += map.get(complement);
            }
            map.put(num, map.getOrDefault(num, 0) + 1);
        }
        return count;
    }

    private static int countPairs(int[] arr, int target) {
        int left = 0;
        int right = arr.length - 1;
        int count = 0;
        while (left < right) {
            int sum = arr[left] + arr[right];
            if (sum < target) {
                left++;
            } else if (sum > target) {
                right--;
            } else {
                if (arr[left] == arr[right]) {
                    int n = right - left + 1;
                    count += (n * (n - 1)) / 2;
                    break;
                }
                int leftcout = 1;
                int rightcout = 1;
                while (left + 1 < right && arr[left] == arr[left + 1]) {
                    leftcout++;
                    left++;
                }
                while (right - 1 > left && arr[right] == arr[right - 1]) {
                    rightcout++;
                    right--;
                }
                count += leftcout * rightcout;
                left++;
                right--;
            }

        }
        return count;
    }
}
