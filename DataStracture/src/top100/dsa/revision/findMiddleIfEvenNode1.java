package top100.dsa.revision;

import top100.dsa.Node;

/**
 * @author lenovo
 * @version 1.0
 * Dsa
 * @since 9/17/2026
 */
public class findMiddleIfEvenNode1 {
    static void main() {
        Node a = new Node(1);
        Node b = new Node(2);
        Node c = new Node(3);
        Node d = new Node(4);
        Node e = new Node(5);
        Node f = new Node(6);
        a.next = b;
        b.next = c;
        c.next = d;
        d.next = e;
        e.next = f;
        //i want to expact first middle number
        Node result = findmiddle(a);
        System.out.println("middle number is " + result.data);
    }

    private static Node findmiddle(Node head) {
        if (head == null)
            return null;
        Node slow = head;
        Node fast = head.next;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;
    }
}
