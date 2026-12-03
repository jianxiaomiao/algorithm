package day14;

// 48. 旋转图像
// 中等
// 给定一个 n × n 的二维矩阵 matrix 表示一个图像。请你将图像顺时针旋转 90 度。

// 你必须在 原地 旋转图像，这意味着你需要直接修改输入的二维矩阵。请不要 使用另一个矩阵来旋转图像。

// 示例 1：

// 输入：matrix = [[1,2,3],[4,5,6],[7,8,9]]
// 输出：[[7,4,1],[8,5,2],[9,6,3]]
// 示例 2：

// 输入：matrix = [[5,1,9,11],[2,4,8,10],[13,3,6,7],[15,14,12,16]]
// 输出：[[15,13,2,5],[14,3,4,1],[12,6,8,9],[16,7,10,11]]
 

// 提示：

// n == matrix.length == matrix[i].length
// 1 <= n <= 20
// -1000 <= matrix[i][j] <= 1000

//我的想法:我好像记得这道题是找规律来着,我先看看
//想起来了,一个边框交换一下顺序就行,换 3 次就好,每次交换当前圈数-1,然后是 n*n,切换 n 圈就好
class Solution {

    void swap(int i1, int j1, int i2, int j2, int[][] matrix){
        int temp = matrix[i1][j1];
        matrix[i1][j1] = matrix[i2][j2];
        matrix[i2][j2] = temp;
    }
    public void rotate(int[][] matrix) {
        int n = matrix.length;
        // 一共有 n / 2 圈（中心单个元素无需旋转）
        for (int i = 0; i < n / 2; i++) {
            int last = n - 1 - i;
            // 遍历当前圈顶边的每个起点（共 last - i 个）
            for (int j = i; j < last; j++) {
                int offset = j - i;
                // 4 个对应位置顺时针轮换（用 3 次 swap 完成）：
                // 1. 左上(i, j) <-> 右上(j, last)
                swap(i, j, j, last, matrix);
                // 2. 左上(i, j) <-> 右下(last, last - offset)
                swap(i, j, last, last - offset, matrix);
                // 3. 左上(i, j) <-> 左下(last - offset, i)
                swap(i, j, last - offset, i, matrix);
            }
        }
    }
}