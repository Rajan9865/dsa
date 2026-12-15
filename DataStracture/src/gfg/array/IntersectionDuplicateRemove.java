package gfg.array;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

/**
 * @author lenovo
 * @version 1.0
 * Dsa
 * @since 12/14/2026
 */
public class IntersectionDuplicateRemove {
    static void main() {
        int[] a = {1, 2, 1, 3, 1};
        int[] b = {3, 1, 3, 4, 1};
        ArrayList<Integer> result = intersection(a, b);
        System.out.println("result: " + result);
    }

    private static ArrayList<Integer> intersection(int[] a, int[] b) {
        Set<Integer> setA = new HashSet<>();
        Set<Integer> result = new HashSet<>();
        for (int num : a) {
            setA.add(num);
        }
        for (int num : b) {
            if (setA.contains(num)) {
                result.add(num);
            }
        }
        return new ArrayList<>(result);
    }
}
