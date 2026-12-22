package gfg.array;

import java.util.ArrayList;
import java.util.Arrays;

/**
 * @author lenovo
 * @version 1.0
 * Dsa
 * @since 12/14/2026
 */
public class SumClosest {
    static void main() {
        int[] arr = {10, 30, 20, 5};
        int target = 25;
//        ArrayList<Integer> result = sumClosest(arr, target);
        ArrayList<Integer> result = sumClosestusingtwopointer(arr, target);
        System.out.println("result: " + result);
    }

    private static ArrayList<Integer> sumClosestusingtwopointer(int[] arr, int target) {
        ArrayList<Integer> result = new ArrayList<>();
        if (arr == null || arr.length < 2) return result;
        Arrays.sort(arr);
        int left = 0;
        int right = arr.length - 1;
        long mindiff = Long.MAX_VALUE;
        long maxgap = -1;
        while (left < right) {
            long sum = arr[left] + arr[right];
            long diff = Math.abs(sum - target);
            long gap = (long) arr[right] - arr[left];
            if (diff < mindiff || (diff == mindiff && gap > maxgap)) {
                mindiff = diff;
                maxgap = gap;
//                result.clear();
                result.add(arr[left]);
                result.add(arr[right]);
            }
            if (sum < target) {
                left++;
            } else {
                right--;
            }
        }
        return result;
    }

    private static ArrayList<Integer> sumClosest(int[] arr, int target) {
        ArrayList<Integer> result = new ArrayList<>();
        if (arr == null || arr.length < 2) {
            return result;
        }
        long minDiff = Long.MAX_VALUE;
        long maxGap = -1;
        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                long sum = arr[i] + arr[j];
                long diff = Math.abs(sum - target);
                long gap = Math.abs(arr[i] - arr[j]);
                if (diff < minDiff || (diff == minDiff && gap > maxGap)) {
                    minDiff = diff;
                    maxGap = gap;
                    result.clear();
                    result.add(Math.min(arr[i], arr[j]));
                    result.add(Math.max(arr[i], arr[j]));
                }
            }
        }
        return result;
    }
}
