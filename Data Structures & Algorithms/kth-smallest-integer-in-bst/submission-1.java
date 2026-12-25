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

class Solution {
    TreeNode res;

    public int kthSmallest(TreeNode root, int k) {
        dfs(root, k);
        return res.val;
    }

    private int dfs(TreeNode x, int k) {
        if (x == null) return 0;
        int leftSize = dfs(x.left, k);
        if (res == null && 1 + leftSize == k) res = x;
        int rightSize = dfs(x.right, k - 1 - leftSize);
        return 1 + leftSize + rightSize;
    }
}
