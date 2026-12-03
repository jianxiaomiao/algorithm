package day15;


// 206. 反转链表
// 简单
// 给你单链表的头节点 head ，请你反转链表，并返回反转后的链表。
 

// 示例 1：


// 输入：head = [1,2,3,4,5]
// 输出：[5,4,3,2,1]
// 示例 2：


// 输入：head = [1,2]
// 输出：[2,1]
// 示例 3：

// 输入：head = []
// 输出：[]
 

// 提示：

// 链表中节点的数目范围是 [0, 5000]
// -5000 <= Node.val <= 5000
 

// 进阶：链表可以选用迭代或递归方式完成反转。你能否用两种方法解决这道题？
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

//我的想法:又是一个单链表,要反转也就是屁股全都反指,那直接开一条新链表呗,新的链表头部是旧链表开头,然后旧链表的不断做新头
class Solution {
    // 方法一（你的思路）：开一条新链表，遍历旧链表不断“头插”到新链表头部
    // 时间复杂度 O(n)，空间复杂度 O(n)（优点：不破坏原链表结构）
    public ListNode reverseList(ListNode head) {
        ListNode newHead = null;
        ListNode cur = head;
        while (cur != null) {
            // 创建一个新节点，它的 next 指向当前的新链表头部，然后它自己成为新的头部
            newHead = new ListNode(cur.val, newHead);
            cur = cur.next;
        }
        return newHead;
    }

    /*
    // 方法二：原地迭代（双指针反转，时间 O(n)，空间 O(1)）
    // 思路：不新建节点，直接把每个节点的 next 指针掉头指向前一个节点 prev
    public ListNode reverseList(ListNode head) {
        ListNode prev = null;
        ListNode curr = head;
        while (curr != null) {
            ListNode nextTemp = curr.next; // 1. 先暂存下一个节点，防止断链
            curr.next = prev;              // 2. 当前节点反指前一个节点
            prev = curr;                   // 3. prev 往前移一步
            curr = nextTemp;               // 4. curr 往前移一步
        }
        return prev; // curr 变成 null 时，prev 刚好停在原来的尾节点（即新头节点）
    }
    */

    /*
    // 方法三：递归（时间 O(n)，空间 O(n) 递归调用栈）
    // 思路：先递归把 head.next 后面的链表全部反转好，再把 head 挂到反转后的尾巴上
    // 以 1 -> 2 -> 3 为例：
    //   1. reverseList(2 -> 3) 返回 3 -> 2（此时 1.next 依然指向 2）
    //   2. head.next.next = head 让 2 指向 1，变成 3 -> 2 -> 1
    //   3. head.next = null 断开 1 -> 2，防止形成 1 <-> 2 的环
    public ListNode reverseList(ListNode head) {
        if (head == null || head.next == null) {
            return head;
        }
        ListNode newHead = reverseList(head.next);
        head.next.next = head;
        head.next = null;
        return newHead;
    }
    */
}
