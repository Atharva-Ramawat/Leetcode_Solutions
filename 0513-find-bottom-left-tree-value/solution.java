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
    int max_Depth =-1;
    int result =0;
    public int findBottomLeftValue(TreeNode root) {
        DFS(root,0);
        return result;
    }
    public void DFS(TreeNode root,int depth){
        if (root == null){
            return;
        }

        if(depth > max_Depth){
            max_Depth = depth;
            result = root.val;
        }

        DFS(root.left,depth +1);
        DFS(root.right,depth+1);
    }
}
