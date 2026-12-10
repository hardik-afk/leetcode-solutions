/*
 * Problem: Reverse Linked List II
 * Problem ID: 92
 * Difficulty: Medium
 * Language: Java
 * Runtime: 0 ms
 * Memory: 42.2 MB
 * Synced From: LeetCode
 * Date: 2026-12-10
 */


class Solution {
    public ListNode reverseBetween(ListNode head, int left, int right) {

        ListNode dummy = new ListNode(0);
        dummy.next = head;

        ListNode prev = dummy;

        // Reach the node just before left
        for (int i = 1; i < left; i++) {
            prev = prev.next;
        }

        ListNode curr = prev.next;
        ListNode before = null;

        // Reverse only left to right
        for (int i = 0; i <= right - left; i++) {
            ListNode next = curr.next;
            curr.next = before;
            before = curr;
            curr = next;
        }

        // Connect the reversed portion
        prev.next.next = curr;
        prev.next = before;

        return dummy.next;
    }
}
