/*
 * Problem: Reverse Linked List II
 * Problem ID: 92
 * Difficulty: Medium
 * Language: Java
 * Runtime: 0 ms
 * Memory: 42.6 MB
 * Synced From: LeetCode
 * Date: 2026-12-10
 */


class Solution {
    public ListNode reverseBetween(ListNode head, int left, int right) {

        ListNode curr = head;
        ListNode before = null;
        ListNode prev = null;

        // Reach the node just before left
        for (int i = 1; i < left; i++) {
            prev = curr;
            curr = curr.next;
        }

        // Save connections
        ListNode beforeLeft = prev;
        ListNode leftNode = curr;

        // Reverse from left to right
        for (int i = left; i <= right; i++) {
            ListNode next = curr.next;
            curr.next = before;
            before = curr;
            curr = next;
        }

        // Reconnect the reversed portion
        if (beforeLeft != null) {
            beforeLeft.next = before;
        } else {
            head = before;
        }

        leftNode.next = curr;

        return head;
    }
}
