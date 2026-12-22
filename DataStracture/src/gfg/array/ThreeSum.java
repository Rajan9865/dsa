package gfg.array;

import java.util.*;

/**
 * @author lenovo
 * @version 1.0
 * Dsa
 * @since 12/17/2026
 */
public class ThreeSum {
    static void main() {
        int[] arr = {12, 3, 6, 1, 6, 9};
        int target = 24;
//        ArrayList<ArrayList<Integer>> result = threeSum(arr, target);
        ArrayList<ArrayList<Integer>> result = threeSumUsingTwoPointer(arr, target);
        System.out.println("three sum: " + result);
    }

    private static ArrayList<ArrayList<Integer>> threeSumUsingTwoPointer(int[] arr, int target) {
        ArrayList<ArrayList<Integer>> result = new ArrayList<>();
        Arrays.sort(arr);
        for (int i = 0; i < arr.length - 2; i++) {
            if (i > 0 && arr[i] == arr[i - 1]) {
                continue;
            }
            int left = i + 1;
            int right = arr.length - 1;
            while (left < right) {
                int sum = arr[i] + arr[left] + arr[right];
                if (sum == target) {
                    ArrayList<Integer> triplet = new ArrayList<>();
                    triplet.add(arr[i]);
                    triplet.add(arr[left]);
                    triplet.add(arr[right]);
                    result.add(triplet);
                    left++;
                    right--;
                    while (left < right && arr[right] == arr[right - 1]) {
                        right--;
                    }
                } else if (sum < target) {
                    left++;
                } else {
                    right--;
                }
            }
        }
        return result;
    }

    private static ArrayList<ArrayList<Integer>> threeSum(int[] arr, int target) {
        Arrays.sort(arr);
        Set<List<Integer>> set = new HashSet<>();
        for (int i = 0; i < arr.length - 2; i++) {
            for (int j = i + 1; j < arr.length - 1; j++) {
                for (int k = j + 1; k < arr.length; k++) {
                    if (arr[i] + arr[j] + arr[k] == target) {
                        set.add(Arrays.asList(arr[i], arr[j], arr[k]));
                    }
                }
            }
        }
        ArrayList<ArrayList<Integer>> result = new ArrayList<>();
        for (List<Integer> triplet : set) {
            result.add(new ArrayList<>(triplet));
        }
        return result;
    }
}
