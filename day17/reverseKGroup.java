package day17;
// 25. K 个一组翻转链表
// 困难
// 给你链表的头节点 head ，每 k 个节点一组进行翻转，请你返回修改后的链表。

// k 是一个正整数，它的值小于或等于链表的长度。如果节点总数不是 k 的整数倍，那么请将最后剩余的节点保持原有顺序。

// 你不能只是单纯的改变节点内部的值，而是需要实际进行节点交换。

 

// 示例 1：


// 输入：head = [1,2,3,4,5], k = 2
// 输出：[2,1,4,3,5]
// 示例 2：



// 输入：head = [1,2,3,4,5], k = 3
// 输出：[3,2,1,4,5]
 

// 提示：
// 链表中的节点数目为 n
// 1 <= k <= n <= 5000
// 0 <= Node.val <= 1000
 

// 进阶：你可以设计一个只用 O(1) 额外内存空间的算法解决此问题吗？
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

//我的想法:简单一点就是把这个链表切分成不同部分,然后对内部进行一个 reverse
//我们需要一个方法->拆分,只要满足当前已拆分 == k->swap这个部分
//swap-->递归处理,或者我们之前的反向
//递归想法:(前面已经处理好的)-> 最后一个节点
//结束条件: 前面已经处理好的只有一个了
//最后一个节点->前面已经处理好的

//while 想法: 1->....->3
// cur: 1 , next: ....->3 , cur.next:1 -> 空, prev = 1 , cur: ....->3
//也就是取出第一个,然后不断再取出后面的,头插
// private ListNode reverseList(ListNode head) {
//         ListNode prev = null;
//         ListNode curr = head;
//         while (curr != null) {
//             ListNode next = curr.next;
//             curr.next = prev;
//             prev = curr;
//             curr = next;
//         }
//         return prev;
//}
class Solution {
    public ListNode reverseKGroup(ListNode head, int k) {
        ListNode dummy = new ListNode(-1, head);
        ListNode pre = dummy;
        ListNode end = dummy;

        while (end.next != null) {
            // 1. 尝试往后找 k 个节点，确定本组结尾 end
            for (int i = 0; i < k && end != null; i++) {
                end = end.next;
            }
            if (end == null) {
                break; // 不足 k 个，不翻转，直接结束
            }

            // 2. 记录本组开头和下一组开头，并断开本组
            ListNode start = pre.next;
            ListNode nextGroup = end.next;
            end.next = null;

            // 3. 翻转本组，并重新接回链表（翻转后 end 是新头，start 是新尾）
            pre.next = reverseList(start);
            start.next = nextGroup;

            // 4. 移动 pre 和 end 到本组末尾，准备处理下一组
            pre = start;
            end = pre;
        }

        return dummy.next;
    }

    private ListNode reverseList(ListNode head) {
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