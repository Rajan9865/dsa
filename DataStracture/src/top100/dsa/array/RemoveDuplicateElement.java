package top100.dsa.array;

/**
 * @author lenovo
 * @version 1.0
 * Dsa
 * @since 12/11/2026
 */
public class RemoveDuplicateElement {
    static void main() {
        int[] nums = {0, 0, 1, 1, 1, 2, 2, 3, 3, 4};
//        int result = removeduplicateelement(nums);
        int result = removeduplicateelement1(nums);
        System.out.println("result: " + result);
    }

    private static int removeduplicateelement1(int[] numbers) {
        if (numbers == null || numbers.length == 0)
            return 0;
        int k = 1;
        for (int i = 1; i < numbers.length; i++) {
            if (numbers[i] != numbers[k - 1]) {
                numbers[k] = numbers[i];
                k++;
            }
        }
        return k;
    }

    private static int removeduplicateelement(int[] numbers) {
        if (numbers == null || numbers.length == 0) {
            return 0;
        }
        int slow = 0;
        for (int fast = 1; fast < numbers.length; fast++) {
            if (numbers[fast] == numbers[slow]) {
                slow++;
                numbers[slow] = numbers[fast];
            }
        }
        return slow + 1;
    }
}
