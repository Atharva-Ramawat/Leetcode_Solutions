class Solution {
    public int minDepth(TreeNode root) {

        if (root == null) {
            return 0;
        }

        int left = minDepth(root.left);
        int right = minDepth(root.right);

        // If left subtree is empty, go right
        if (left == 0) {
            return 1 + right;
        }

        // If right subtree is empty, go left
        if (right == 0) {
            return 1 + left;
        }

        // Both subtrees exist: take minimum
        return 1 + Math.min(left, right);
    }
}
