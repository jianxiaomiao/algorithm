package day18;
// 104. 二叉树的最大深度

// 简单
// 给定一个二叉树 root ，返回其最大深度。

// 二叉树的 最大深度 是指从根节点到最远叶子节点的最长路径上的节点数。

// 示例 1：

// 输入：root = [3,9,20,null,null,15,7]
// 输出：3
// 示例 2：

// 输入：root = [1,null,2]
// 输出：2

// 提示：

// 树中节点的数量在 [0, 104] 区间内。
// -100 <= Node.val <= 100

/**
 * Definition for a binary tree node.
 * public class TreeNode {
 * int val;
 * TreeNode left;
 * TreeNode right;
 * TreeNode() {}
 * TreeNode(int val) { this.val = val; }
 * TreeNode(int val, TreeNode left, TreeNode right) {
 * this.val = val;
 * this.left = left;
 * this.right = right;
 * }
 * }
 */

// 我的想法:找深度我记得平衡二叉树是有公式的,这里不是平衡的
// 那么我们只要走过中间节点就+1 深度,走回去就-1,我们不断记录深度最大值
// 我们这里还是使用中序遍历
class Solution {
    private int maxDep = 0; // 成员变量，所有递归共用

    public int maxDepth(TreeNode root) {
        dfs(root, 1);
        return maxDep;
    }

    private void dfs(TreeNode node, int nowDep) {
        if (node == null) {
            return;
        }
        // 在非空节点处更新最大深度，避免 -1 绕弯
        maxDep = Math.max(maxDep, nowDep);
        dfs(node.left, nowDep + 1);
        dfs(node.right, nowDep + 1);
    }
}