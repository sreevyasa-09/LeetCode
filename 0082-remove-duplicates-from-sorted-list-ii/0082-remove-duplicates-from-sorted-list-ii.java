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
    public ListNode deleteDuplicates(ListNode head) {
        
        ListNode dummy = new ListNode(0);
        dummy.next = head;

        ListNode prev = dummy;
        ListNode curr = head;

        while(curr != null){
            if(curr.next != null && curr.val == curr.next.val){
                ListNode run = curr;

                // Move run until the duplicate group ends
                while(run != null && run.val == curr.val){
                    run = run.next;
                }
                prev.next = run;
                curr = run;
            }
            else {
                prev = curr;
                curr = curr.next;
            }
        }
        return dummy.next;
    }
}