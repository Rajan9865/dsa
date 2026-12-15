package gfg.array;

import java.util.ArrayList;
import java.util.HashSet;

/**
 * @author lenovo
 * @version 1.0
 * Dsa
 * @since 12/11/2026
 */
public class Intersection {
    static void main() {
//        int[] a = {1, 2, 4, 3, 5, 6};
        int[] a = {1, 2, 1, 3, 1};
//        int[] b = {3, 4, 5, 6, 7};
        int[] b = {3, 1, 3, 4, 1};

        ArrayList<Integer> result = intersection(a, b);
        System.out.println(result);
    }

    private static ArrayList<Integer> intersection(int[] num1, int[] num2) {
        HashSet<Integer> set = new HashSet<>();
        for (int num : num2) {
            set.add(num);
        }
        ArrayList<Integer> result = new ArrayList<>();
        for (int num : num1) {
            if (set.contains(num)) {
                result.add(num);
            }
        }
        return result;
    }
}
