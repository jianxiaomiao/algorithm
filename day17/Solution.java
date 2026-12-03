package day17;

// 142. 环形链表 II
// 中等
// 给定一个链表的头节点  head ，返回链表开始入环的第一个节点。 如果链表无环，则返回 null。

// 如果链表中有某个节点，可以通过连续跟踪 next 指针再次到达，则链表中存在环。 为了表示给定链表中的环，评测系统内部使用整数 pos 来表示链表尾连接到链表中的位置（索引从 0 开始）。如果 pos 是 -1，则在该链表中没有环。注意：pos 不作为参数进行传递，仅仅是为了标识链表的实际情况。

// 不允许修改 链表。

 

// 示例 1：



// 输入：head = [3,2,0,-4], pos = 1
// 输出：返回索引为 1 的链表节点
// 解释：链表中有一个环，其尾部连接到第二个节点。
// 示例 2：



// 输入：head = [1,2], pos = 0
// 输出：返回索引为 0 的链表节点
// 解释：链表中有一个环，其尾部连接到第一个节点。
// 示例 3：



// 输入：head = [1], pos = -1
// 输出：返回 null
// 解释：链表中没有环。
 

// 提示：

// 链表中节点的数目范围在范围 [0, 104] 内
// -105 <= Node.val <= 105
// pos 的值为 -1 或者链表中的一个有效索引
 

// 进阶：你是否可以使用 O(1) 空间解决此题？

//我的想法:
//第一啊,肯定是判定是否有环,然后找到环之后开始找起点
//快慢指针肯定是可以找到环,有环 fast 一定可以追上 slow
//但是起点如何寻找?->相遇之后,fast我们知道我们要么是在环中间,要么刚好是在环起点
//观察起点发现:被 2 个指向--那么我们可以从开头派一个指针开始指,然后判断这个被指的下一个和环里面的时候有重复,也就是 fast 不动了,slow 一直遍历直到 fast
//只有 2 个节点的环需要特判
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
public class Solution {
    public ListNode detectCycle(ListNode head) {
        ListNode slow = head;
        ListNode fast = head;

        // 1. 快慢指针判断是否有环
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            if (slow == fast) {
                // 2. 相遇后，一个从 head 出发，一个从相遇点出发，每次 1 步
                ListNode pre = head;
                while (pre != slow) {
                    pre = pre.next;
                    slow = slow.next;
                }
                return pre; // 再次相遇点即入环点
            }
        }
        return null;
    }
}