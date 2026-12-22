package gfg.array;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;

/**
 * @author lenovo
 * @version 1.0
 * Dsa
 * @since 12/21/2026
 */
public class GetPairs {
    static void main() {
//        int[] arr = {-1, 0, 1, 2, -1, -4};
        int[] arr = {-1, 0, 1, 2, -1, -4};
//        ArrayList<ArrayList<Integer>> pairs = getPairs(arr);
        ArrayList<ArrayList<Integer>> pairs = getPairsUsingTwoPointer(arr);
        System.out.println(" the pairs are:" + pairs);
    }

    private static ArrayList<ArrayList<Integer>> getPairsUsingTwoPointer(int[] arr) {
        ArrayList<ArrayList<Integer>> result = new ArrayList<>();
        Arrays.sort(arr);
        int left = 0;
        int right = arr.length - 1;
        while (left < right) {
            int sum = arr[left] + arr[right];
            if (sum == 0) {
                ArrayList<Integer> pair = new ArrayList<>();
                pair.add(arr[left]);
                pair.add(arr[right]);
                result.add(pair);
                left++;
                right--;
                while (left < right && arr[left] == arr[left - 1]) {
                    left++;
                }
                while (left < right && arr[right] == arr[right + 1]) {
                    right--;
                }
            } else if (sum < 0) {
                left++;
            } else {
                right--;
            }
        }
        return result;
    }

    private static ArrayList<ArrayList<Integer>> getPairs(int[] arr) {
        HashSet<String> set = new HashSet<>();
        ArrayList<ArrayList<Integer>> result = new ArrayList<>();
        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if ((long) arr[i] + arr[j] == 0) {
                    int first = Math.min(arr[i], arr[j]);
                    int second = Math.max(arr[i], arr[j]);
                    String key = first + "," + second;
                    if (set.add(key)) {
                        ArrayList<Integer> pair = new ArrayList<>();
                        pair.add(first);
                        pair.add(second);
                        result.add(pair);
                    }
                }
            }
        }
        // Sort final list of pairs
        Collections.sort(result, (x, y) -> {
            if (!x.get(0).equals(y.get(0))) {
                return Integer.compare(x.get(0), y.get(0));
            }
            return Integer.compare(x.get(1), y.get(1));
        });
        return result;
    }
}
