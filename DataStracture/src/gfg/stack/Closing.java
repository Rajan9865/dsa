package gfg.stack;

import java.util.Stack;

/**
 * @author lenovo
 * @version 1.0
 * Dsa
 * @since 12/16/2026
 */
public class Closing {
    static void main() {
        String s = "[ABC[23]][89]";
        int pos = 0;
//        int result = closing(s, pos);
        int result = closing2ndApproach(s, pos);
        System.out.println(STR."closing: \{result}");
    }

    private static int closing2ndApproach(String s, int pos) {
        Stack<Integer> stack = new Stack<>();
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == '[') {
                stack.push(i);
            } else if (s.charAt(i) == ']') {
                stack.pop();
                if (stack.isEmpty()) {
                    return i;
                }
            }
        }
        return -1;
    }

    private static int closing(String s, int pos) {
        int count = 0;
        for (int i = pos; i < s.length(); i++) {
            if (s.charAt(i) == '[') {
                count++;
            } else if (s.charAt(i) == ']') {
                count--;
            }
            if (count == 0) {
                return i;
            }
        }
        return -1;
    }
}
