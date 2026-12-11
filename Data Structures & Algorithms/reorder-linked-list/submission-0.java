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
    public void reorderList(ListNode head) {
        ListNode current = head;

        while(current != null && current.next != null){
            
            ListNode prev = current;
            while(prev.next.next != null){
                prev = prev.next;
            }

            ListNode last = prev.next;
            prev.next = null;

            ListNode next = current.next;
            current.next= last;
            last.next = next;
            current = next;
        }
    }
}
