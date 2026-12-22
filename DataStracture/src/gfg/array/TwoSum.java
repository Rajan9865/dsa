package gfg.array;

import java.util.ArrayList;
import java.util.HashSet;

/**
 * @author lenovo
 * @version 1.0
 * Dsa
 * @since 12/16/2026
 */
public class TwoSum {
    static void main() {
        int[] arr = {2, 9, 10, 4, 15};
        int target = 12;
//        ArrayList<Integer> result = twoSum(arr, target);
        ArrayList<Integer> result = twoSum2ndApproach(arr, target);
        System.out.println("two sum result: " + result);
    }

    private static ArrayList<Integer> twoSum2ndApproach(int[] arr, int target) {
        HashSet<Integer> set = new HashSet<>();
        for (int num : arr) {
            int complement = target - num;
            if (set.contains(complement)) {
                ArrayList<Integer> result = new ArrayList<>();
                result.add(complement);
                result.add(num);
                return result;
            }
            set.add(num);
        }
        return new ArrayList<>();
    }

    private static ArrayList<Integer> twoSum(int[] arr, int target) {
        ArrayList<Integer> result = new ArrayList<>();
        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (target == arr[i] + arr[j]) {
                    result.add(arr[i]);
                    result.add(arr[j]);
                    return result;
                }
            }
        }
        return result;
    }
}
