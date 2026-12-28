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
    public boolean isUnivalTree(TreeNode root) {
        if(root == null){
            return true;
        }
        int unival = root.val;
        boolean res = true;
        return dfs(root,unival);
    }
    public boolean dfs(TreeNode root,int unival){
        boolean res= true;
        if(root==null){
            return true;
        }
        if(root.val != unival){
            return false;
        }
        return dfs(root.left,unival) && dfs(root.right,unival);
    }
}