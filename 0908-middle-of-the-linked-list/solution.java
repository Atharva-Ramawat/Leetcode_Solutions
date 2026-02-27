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
    int mid;
    public ListNode middleNode(ListNode head) {
        int count = 0 ;
        ListNode prev = head ;

        if (head == null){
            return head;
        }
        while(head.next != null){
            count++ ;
            head = head.next;
        }

        head = prev ;
        
        if(count %2 == 0){
          mid = count/2 ;
        }
        if(count %2 == 1){
          mid = count/2 +1;
        }

        while (mid != 0){
            mid --;
            head = head.next ;
        
        }
        if (mid == 0){
            return head;
        }

    return head;
    }
}
