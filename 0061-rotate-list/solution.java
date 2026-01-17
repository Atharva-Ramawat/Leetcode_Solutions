/**
 * Definition for singly-linked list.
    ublic class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public ListNode rotateRight(ListNode head, int k) {
       if (head == null || head.next == null) return head;

        ListNode temp = head;
        int len = 0;
        while (temp != null) {
            len++;
            temp = temp.next;
        }

        k = k % len; 

        ListNode curr = head;
        ListNode prev = null;
        int count = 0;
        
        while(count < k){
            curr = head; 
            prev = null;

            while(curr.next != null){
                prev = curr;
                curr = curr.next;
            }

            curr.next = head;
            prev.next = null;
            head = curr;

            count++;
        }
        return head;
    }
}
