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
    public int pathSum(TreeNode root, int targetSum) {
        if (root == null){
            return 0;
        }
        int count = sum(root,targetSum,0,0);
        count += pathSum(root.left, targetSum);
        count += pathSum(root.right, targetSum);
        return count;
    }
    public int sum(TreeNode root,int targetSum,int count,long sum){
        if (root == null){
            return count;
        }
        
        sum += root.val;
        if(sum == targetSum){
            count ++;
            
        }
        
        count = sum(root.left,targetSum,count,sum);
        count = sum(root.right,targetSum,count,sum);

        return count;
    }
}