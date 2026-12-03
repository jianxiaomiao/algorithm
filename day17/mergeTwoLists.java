package day17;

// 21. 合并两个有序链表
// 简单
// 给定两个已排序链表的头节点 list1 和 list2。

// 将这两个链表合并为一个 有序链表。合并后的链表必须包含原来两个链表的所有节点，并通过重新调整节点之间的链接，使节点值按照非递减顺序排列。

// 返回 合并后链表的头节点。

 

// 示例 1：


// 输入：l1 = [1,2,4], l2 = [1,3,4]
// 输出：[1,1,2,3,4,4]
// 示例 2：

// 输入：l1 = [], l2 = []
// 输出：[]
// 示例 3：

// 输入：l1 = [], l2 = [0]
// 输出：[0]
 

// 提示：

// 两个链表的节点数目范围是 [0, 50]
// -100 <= Node.val <= 100
// l1 和 l2 均按 非递减顺序 排列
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

//我的想法:首先判断 1 或者 2 是不是空的,是的话直接输出->2 or 1 or 空
//然后l1 一个指针 l2 一个指针
//使用尾插法,构造一个新链表
class Solution {
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        ListNode dummy = new ListNode(-1); // 虚拟头节点，固定不动
        ListNode tail = dummy;             // 尾指针，永远指向新链表的最后一个节点

        ListNode l1 = list1;
        ListNode l2 = list2;

        while (l1 != null && l2 != null) {
            if (l1.val <= l2.val) {
                tail.next = l1; // 1. 接到尾巴后面
                l1 = l1.next;   // 2. l1 指针后移
            } else {
                tail.next = l2;
                l2 = l2.next;
            }
            tail = tail.next;   // 3. 尾指针后移到新的尾巴
        }

        // 有一条链走完了，直接把另一条剩下的整段接在后面
        tail.next = (l1 != null) ? l1 : l2;

        return dummy.next;
    }
}