package gfg.array;

import java.util.Arrays;

/**
 * @author lenovo
 * @version 1.0
 * Dsa
 * @since 12/11/2026
 */
public class CountTriplet {
    static void main() {
//        int[] arr = {1, 5, 3, 2, 4};
        int[] arr = {3, 16, 16, 7, 9, 16, 12, 16, 6, 9};
        System.out.println(" triplet count :" + countTriplet(arr));
    }

    private static int countTriplet(int[] number) {
        Arrays.sort(number);
        int count = 0;
        for (int i = number.length - 1; i >= 0; i--) {
            int left = 0;
            int right = i - 1;
            while (left < right) {
                int sum = number[left] + number[right];
                if (sum == number[i]) {
                    count++;
                    int leftvalue = number[left];
                    int rightvalue = number[right];
                    while (left < right && number[left] == leftvalue) {
                        left++;
                    }
                    while (left < right && number[right] == rightvalue) {
                        rightvalue--;
                    }
                } else if (sum < number[i]) {
                    left++;
                } else {
                    right--;
                }
            }
        }
        return count;
    }
}
