/*
 * Problem: Reverse Linked List
 * Problem ID: 206
 * Difficulty: Easy
 * Language: Java
 * Runtime: 0 ms
 * Memory: 43.7 MB
 * Synced From: LeetCode
 * Date: 2026-12-08
 */

class Solution {
    public ListNode reverseList(ListNode head) {

        ListNode prev = null;
        ListNode curr = head;

        while (curr != null) {
            ListNode next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }

        return prev;
    }
}