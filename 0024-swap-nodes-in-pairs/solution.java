/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public ListNode swapPairs(ListNode head) {
        // A dummy node simplifies handling the head, which will change.
        ListNode dummy = new ListNode(0);
        dummy.next = head;

        // 'prev' points to the node right before the pair to be swapped.
        ListNode prev = dummy;
        // 'current' points to the first node of the pair.
        ListNode current = head;

        // Loop as long as there's a complete pair to swap.
        while (current != null && current.next != null) {
            // 1. Identify the nodes to be swapped and the rest of the list.
            ListNode firstNode = current;
            ListNode secondNode = current.next;
            ListNode restOfList = secondNode.next;

            // 2. Perform the swap by rewiring pointers.
            prev.next = secondNode;   // Previous part now points to the second node.
            secondNode.next = firstNode; // Second node points back to the first.
            firstNode.next = restOfList; // First node points to the rest of the list.

            // 3. Move pointers forward for the next iteration.
            prev = firstNode;      // The new 'prev' is the tail of the pair we just swapped.
            current = restOfList; // The new 'current' is the start of the next pair.
        }

        // The dummy's next pointer now correctly points to the new head.
        return dummy.next;
    }
}
