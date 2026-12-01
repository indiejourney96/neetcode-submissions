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
    public ListNode reverseBetween(ListNode head, int left, int right) {

        // No reversal needed
        if (left == right) {
            return head;
        }

        ListNode dummy = new ListNode(0);
        dummy.next = head;

        ListNode prev = dummy;

        // Move prev to the node before left
        for (int i = 1; i < left; i++) {
            prev = prev.next;
        }

        // Identify the sublist to reverse
        ListNode subHead = prev.next;
        ListNode subTail = subHead;

        for (int i = left; i < right; i++) {
            subTail = subTail.next;
        }

        // Save the remaining list
        ListNode next = subTail.next;

        // Disconnect the sublist
        subTail.next = null;

        // Reverse the sublist using your existing solution
        ListNode reversedHead = reverseList(subHead);

        // Reconnect the three sections
        prev.next = reversedHead;
        subHead.next = next;

        return dummy.next;
    }

    // Original reverse linked list solution
    private ListNode reverseList(ListNode head) {
        ListNode prev = null;
        ListNode cur = head;

        while (cur != null) {
            ListNode tmp = cur.next;
            cur.next = prev;
            prev = cur;
            cur = tmp;
        }

        return prev;
    }
}

// Recursion
// Time Complexity: O(n)
// Space Complexity: O(1)