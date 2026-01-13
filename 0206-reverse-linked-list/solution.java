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
    public ListNode reverseList(ListNode head) {
        ListNode curr = head;
        ListNode prev = null;
        ListNode next_temp;
        if (curr== null || curr.next == null) {
            return curr;
        }

        while (curr != null) {
            
            next_temp = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next_temp;
        }
        return prev;
    }
}
