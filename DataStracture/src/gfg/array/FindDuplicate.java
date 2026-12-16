package gfg.array;

import java.util.HashSet;
import java.util.Set;

/**
 * @author lenovo
 * @version 1.0
 * Dsa
 * @since 12/15/2026
 */
public class FindDuplicate {
    static void main() {
        int[] arr = {1, 3, 2, 3, 4, 4, 4};
//        int result = findDuplicate(arr);
        int result = findDuplicateUsingOrderOfn(arr);
        System.out.println("the duplicate value is " + result);
    }

    private static int findDuplicateUsingOrderOfn(int[] arr) {
        int slow = arr[0];
        int fast = arr[arr[0]];
        while (slow != fast) {
            slow = arr[slow];
            fast = arr[arr[fast]];
        }
        slow = 0;
        while (slow != fast) {
            slow = arr[slow];
            fast = arr[fast];
        }
        return slow;
    }

    private static int findDuplicate(int[] arr) {
        Set<Integer> set = new HashSet<>();
        for (int num : arr) {
            if (!set.add(num)) {
                return num;
            }
        }
        return -1;
    }
}
