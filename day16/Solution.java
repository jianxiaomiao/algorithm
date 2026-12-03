package day16;

// 141. 环形链表
// 简单
// 给你一个链表的头节点 head ，判断链表中是否有环。

// 如果链表中有某个节点，可以通过连续跟踪 next 指针再次到达，则链表中存在环。 为了表示给定链表中的环，评测系统内部使用整数 pos 来表示链表尾连接到链表中的位置（索引从 0 开始）。注意：pos 不作为参数进行传递 。仅仅是为了标识链表的实际情况。

// 如果链表中存在环 ，则返回 true 。 否则，返回 false 。

 

// 示例 1：



// 输入：head = [3,2,0,-4], pos = 1
// 输出：true
// 解释：链表中有一个环，其尾部连接到第二个节点。
// 示例 2：



// 输入：head = [1,2], pos = 0
// 输出：true
// 解释：链表中有一个环，其尾部连接到第一个节点。
// 示例 3：



// 输入：head = [1], pos = -1
// 输出：false
// 解释：链表中没有环。
 

// 提示：

// 链表中节点的数目范围是 [0, 104]
// -105 <= Node.val <= 105
// pos 为 -1 或者链表中的一个 有效索引 。
 

// 进阶：你能用 O(1)（即，常量）内存解决此问题吗？
/**
 * Definition for singly-linked list.
 * class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 */

//我的想法:简单点的,直接使用使用一个数组来表示是否 visit 过,但是要 o(1)的内存,那没话说了呀
//直接上快慢指针,一个走 1 步,一个走 2 步,这样走了之后只要没有重叠就没有环,也就是 fast 或者 slow 走到 null,要是重合了或者 fast 走了一个循环回来
// 比 slow 还慢,就是有环
public class Solution {
    public boolean hasCycle(ListNode head) {
        ListNode slow = head;
        ListNode fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            if (slow == fast) {
                return true; // 快慢指针相遇，说明有环
            }
        }
        return false; // fast 走到尽头，说明无环
    }
}