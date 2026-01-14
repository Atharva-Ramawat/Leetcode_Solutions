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
    public ListNode removeNthFromEnd(ListNode head, int n) {
           
    ListNode prev =null;
    ListNode curr = head;
    int count = 1;

    while (curr.next != null) {

        curr = curr.next;
        count++ ;

    }

    if (count == n) {
        return head.next;
    }
    
    count = count - n;
    prev = head;
    int c1 = 1;

    while(c1 != count ){
        prev = prev.next;
        c1++;
    }

    prev.next = prev.next.next;

    return head;
}
    }

