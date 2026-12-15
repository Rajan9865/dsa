package gfg.array;

/**
 * @author lenovo
 * @version 1.0
 * Dsa
 * @since 12/14/2026
 */
public class DominantPairs {
    static void main(String[] args) {
//        int[] arr = {10, 2, 2, 1};
        int[] arr = {10, 8, 2, 1, 1, 2};
        int result = dominantPairs(arr);
        System.out.println("result = " + result);
    }

    private static int dominantPairs(int[] arr) {
        int mid = arr.length / 2;
        int count = 0;
        for (int i = 0; i < mid; i++) {
            for (int j = mid; j < arr.length; j++) {
                if (arr[i] >= 5 * arr[j]) {
                    count++;
                }
            }
        }
        return count;
    }
}
