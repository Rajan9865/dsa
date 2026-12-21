package gfg.array;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;

/**
 * @author lenovo
 * @version 1.0
 * Dsa
 * @since 12/18/2026
 */
public class FindUnion {
    static void main() {
        int[] a = {2, 2, 3, 4, 5};
        int[] b = {1, 1, 2, 3, 4};
//        ArrayList<Integer> result = findUnion(a, b);
        ArrayList<Integer> result = findUnionUsingTwoPointerApproach(a, b);
        System.out.println("the result is " + result);
    }

    private static ArrayList<Integer> findUnionUsingTwoPointerApproach(int[] a, int[] b) {
        ArrayList<Integer> result = new ArrayList<>();
        int i = 0;
        int j = 0;
        while (i < a.length && j < b.length) {
            int value;
            if (a[i] < b[j]) {
                value = a[i];
                i++;
            } else if (a[i] > b[j]) {
                value = b[j];
                j++;
            } else {
                value = a[i];
                i++;
                j++;
            }
            if (result.isEmpty() || result.get(result.size() - 1) != value) {
                result.add(value);
            }
        }
        while (i < a.length) {
            if (result.isEmpty() || result.get(result.size() - 1) != a[i]) {
                result.add(a[i]);
            }
            i++;
        }
        while (j < b.length) {
            if (result.isEmpty() || result.get(result.size() - 1) != b[j]) {
                result.add(b[j]);
            }
            j++;
        }
        return result;
    }

    private static ArrayList<Integer> findUnion(int[] a, int[] b) {
        HashSet<Integer> set = new HashSet<>();
        for (int num : a) {
            set.add(num);
        }
        for (int num : b) {
            set.add(num);
        }
        ArrayList<Integer> result = new ArrayList<>(set);
        Collections.sort(result);
        return result;
    }
}
