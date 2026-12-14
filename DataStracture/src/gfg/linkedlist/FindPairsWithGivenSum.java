package gfg.linkedlist;

import java.util.ArrayList;

/**
 * @author lenovo
 * @version 1.0
 * Dsa
 * @since 12/11/2026
 */
public class FindPairsWithGivenSum {
    static void main() {
        DoubleNode a = new DoubleNode(1);
        DoubleNode b = new DoubleNode(2);
        DoubleNode c = new DoubleNode(3);
        DoubleNode d = new DoubleNode(4);

        a.next = b;
        b.next = c;
        c.next = d;

        b.prev = a;
        c.prev = b;
        d.prev = c;
        int target = 5;
        ArrayList<Integer> array = toArrayprint(a);
        System.out.println("DLL as Array: " + array);
        ArrayList<ArrayList<Integer>> result = findPairsWithGivenSum(a, target);
        System.out.println("result: " + result);
    }

    private static ArrayList<ArrayList<Integer>> findPairsWithGivenSum(DoubleNode head, int target) {
        ArrayList<ArrayList<Integer>> result = new ArrayList<>();
        if (head == null) {
            return result;
        }
        DoubleNode left = head;
        DoubleNode right = head;
        while (right.next != null) {
            right = right.next;
        }
        while (left != right && left.prev != right) {
            int sum = left.data + right.data;
            if (sum == target) {
                ArrayList<Integer> pair = new ArrayList<>();
                pair.add(left.data);
                pair.add(right.data);
                result.add(pair);
                left = left.next;
                right = right.prev;
            } else if (sum < target) {
                left = left.next;
            } else {
                right = right.prev;
            }
        }
        return result;
    }

    private static ArrayList<Integer> toArrayprint(DoubleNode head) {
        ArrayList<Integer> array = new ArrayList<>();
        while (head != null) {
            array.add(head.data);
            head = head.next;
        }
        return array;
    }
}
