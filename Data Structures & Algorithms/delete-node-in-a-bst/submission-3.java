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
    public TreeNode deleteNode(TreeNode root, int key) {
        if (root == null) return null;

        int cmp = key - root.val;
        if (cmp < 0) {
            root.left = deleteNode(root.left, key);
            return root;
        } else if (cmp > 0) {
            root.right = deleteNode(root.right, key);
            return root;
        } else {
            if (root.left == null) return root.right;
            if (root.right == null) return root.left;

            TreeNode temp = root;
            TreeNode cur = min(root.right);
            cur.right = deleteMin(temp.right);
            cur.left = temp.left;
            return cur;
        }
        
    }

     private TreeNode min(TreeNode node) {
        if (node.left == null) return node;
        else                   return min(node.left);
    }

    private TreeNode deleteMin(TreeNode x) {
        if (x == null) return null;
        if (x.left == null) return x.right;
        x.left = deleteMin(x.left);
        return x;
    }
}