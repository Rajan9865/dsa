package gfg.array;

/**
 * @author lenovo
 * @version 1.0
 * Dsa
 * @since 12/15/2026
 */
public class IargestPairSum {
    static void main() {
        int[] arr = {12, 34, 10, 6, 40};
//        int result = largestPairSum(arr);
        int result = largestPairSumUsingOrderOfn(arr);
        System.out.println("The largest pair sum is " + result);
    }

    private static int largestPairSumUsingOrderOfn(int[] arr) {
        int max1 = Integer.MIN_VALUE;
        int max2 = Integer.MIN_VALUE;
        for (int num : arr) {
            if (num > max1) {
                max2 = max1;
                max1 = num;
            } else if (num > max2) {
                max2 = num;
            }
        }
        return max1 + max2;
    }

    private static int largestPairSum(int[] arr) {
        int maxSum = Integer.MIN_VALUE;
        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                int sum = arr[i] + arr[j];
                maxSum = Math.max(sum, maxSum);
            }
        }
        return maxSum;
    }
}
