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

        ListNode prev = null;
        ListNode curr = head;
        
        while(curr != null) {
            ListNode next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }
        return prev;
    }

    public ListNode reverseList1(ListNode head) {
        ListNode last = head; // get last n
        while (last != null && last.next != null) {
            last = last.next;
        }

        reverse(head);
        return last;
    }

    private ListNode reverse(ListNode x) {
        if (x == null) {
            return null;
        }

        ListNode prev = x;
        ListNode next = reverse(x.next);
        if (next != null) {
            next.next = prev;
            prev.next = null;
        }
        return prev;
    }

    /** Use extra memory*/

    // public ListNode reverseList(ListNode head) {

    //     ListNode reverseList = null;
    //     while(head != null) {
    //         ListNode node = new ListNode();
    //         node.val = head.val;
    //         node.next = reverseList;
    //         reverseList = node;

    //         head = head.next;
    //     }

    //     return reverseList;
        
    // }
}
