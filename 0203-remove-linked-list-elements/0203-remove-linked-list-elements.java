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
    public ListNode removeElements(ListNode head, int val) {

        ListNode curr = new ListNode(0);
        curr.next = head;

        ListNode curr1 = curr;

        if(curr1 == null) return null;
        while(curr1.next != null){
            if(curr1.next.val == val){
                curr1.next = curr1.next.next;
            }else{
                curr1 = curr1.next;
            }
        }
        return curr.next;
    }
}