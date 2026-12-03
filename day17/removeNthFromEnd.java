package day17;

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
        // 定义快慢指针
        ListNode fast = head;
        ListNode slow = head;

        // 快指针先走 n 步
        for (int i = 0; i < n; i++) {
            fast = fast.next;
        }

        // 如果 fast 已经到头了，说明要删除的是头节点
        if (fast == null) {
            return head.next;
        }

        // 快慢指针一起走，直到快指针的下一个是 null
        // 此时慢指针就指向了倒数第 n 个节点的前一个节点
        while (fast.next != null) {
            fast = fast.next;
            slow = slow.next;
        }

        // 删除 slow 的下一个节点（即倒数第 n 个节点）
        slow.next = slow.next.next;

        return head;
    }
}