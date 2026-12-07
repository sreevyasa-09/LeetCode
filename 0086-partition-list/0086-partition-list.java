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
    public ListNode partition(ListNode head, int x) {
        ListNode less = new ListNode(0);
        ListNode great = new ListNode(0);

        ListNode p1 = less;
        ListNode p2 = great;
        ListNode curr = head;

        while(curr != null){
            if(curr.val < x){
                p1.next = curr;
                p1 = p1.next;
            }
            if(curr.val >= x){
                p2.next = curr;
                p2 =  p2.next;
            }
            curr = curr.next;
        }
        p2.next = null;
        p1.next = great.next;

        return less.next;
    }
}