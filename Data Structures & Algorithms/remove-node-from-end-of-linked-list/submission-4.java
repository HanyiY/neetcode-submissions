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
        ListNode dummy = new ListNode(-1);
        dummy.next = head;
        ListNode cur = dummy;
        for (int i = 0; i < n; i++) {
            cur = cur.next;
        }

        ListNode nth = dummy;
        while (cur.next != null) {
            nth = nth.next;
            cur = cur.next;
        }

        ListNode next2 = nth.next.next;
        ListNode next1 = nth.next;
        nth.next = next2;
        // next1.next = null;

        return dummy.next;

    }
}
