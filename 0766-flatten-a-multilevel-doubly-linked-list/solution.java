/*
// Definition for a Node.
class Node {
    public int val;
    public Node prev;
    public Node next;
    public Node child;
};
*/

class Solution {
    public Node flatten(Node head) {
        if (head == null) {
            return null;
        }

        Node current = head;
        while (current != null) {
            if (current.child == null) {
                current = current.next;
                continue;
            }

            Node childTail = current.child;
            while (childTail.next != null) {
                childTail = childTail.next;
            }

            Node originalNext = current.next;

            current.next = current.child;
            current.child.prev = current;

            if (originalNext != null) {
                childTail.next = originalNext;
                originalNext.prev = childTail;
            }

            current.child = null;
            
        }
        return head;
    }
}
