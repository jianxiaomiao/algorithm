package day18;

// 226. 翻转二叉树
// 简单
// 给你一棵二叉树的根节点 root ，翻转这棵二叉树，并返回其根节点。

 

// 示例 1：



// 输入：root = [4,2,7,1,3,6,9]
// 输出：[4,7,2,9,6,3,1]
// 示例 2：



// 输入：root = [2,1,3]
// 输出：[2,3,1]
// 示例 3：

// 输入：root = []
// 输出：[]
 

// 提示：

// 树中节点数目范围在 [0, 100] 内
// -100 <= Node.val <= 100
/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */

//我的想法,先从底层开始翻转,不断 dfs 到下面的节点,中间就翻转一次
class Solution {
    public TreeNode invertTree(TreeNode root) {
        dfs(root);
        return root;
    }

    private void dfs(TreeNode node) {
        if (node == null) return;
        dfs(node.left);   // 左
        TreeNode left = node.left;
        node.left = node.right;
        node.right = left;
        dfs(node.left);  // 右
    }
}
