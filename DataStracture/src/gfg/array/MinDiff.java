package gfg.array;

/**
 * @author lenovo
 * @version 1.0
 * Dsa
 * @since 12/18/2026
 */
public class MinDiff {
    static void main() {
        int[] a = {1, 4, 10};
        int[] b = {2, 15, 20};
        int[] c = {10, 12};
//        int result = minDiff(a, b, c);
        int result = minDiffUsingThreePointer(a, b, c);
        System.out.println("Minimum difference is " + result);
    }

    private static int minDiffUsingThreePointer(int[] a, int[] b, int[] c) {
        int i = 0;
        int j = 0;
        int k = 0;
        long minDiff = Long.MAX_VALUE;
        while (i < a.length && j < b.length && k < c.length) {
            int minValue = Math.min(a[i],
                    Math.min(b[j], c[k]));
            int maxValue = Math.max(a[i],
                    Math.max(b[j], c[k]));
            long currentDiff = (long) maxValue - minValue;
            minDiff = Math.min(minDiff, currentDiff);
            if (minDiff == 0) {
                return 0;
            }
            if (a[i] == minValue) {
                i++;
            } else if (b[j] == minValue) {
                j++;
            } else {
                k++;
            }
        }
        return (int) minDiff;
    }

    private static int minDiff(int[] a, int[] b, int[] c) {
        int minDiff = Integer.MAX_VALUE;
        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < b.length; j++) {
                for (int k = 0; k < c.length; k++) {
                    int diff1 = Math.abs(a[i] - b[j]);
                    int diff2 = Math.abs(b[j] - c[k]);
                    int diff3 = Math.abs(c[k] - a[i]);
                    int currentDiff = Math.max(diff1, Math.max(diff2, diff3));
                    minDiff = Math.min(minDiff, currentDiff);
                }
            }
        }
        return minDiff;
    }
}
