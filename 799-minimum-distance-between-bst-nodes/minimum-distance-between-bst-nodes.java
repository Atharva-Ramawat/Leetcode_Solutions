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
    
    public int minDiffInBST(TreeNode root) {
        List<Integer> list = new ArrayList<>();

        dfs( root, list);
        int minDiff =Integer.MAX_VALUE;
        for(int i =0;i<list.size();i++){
            for(int j=i+1;j<list.size();j++){
                int min = Math.abs(list.get(i) - list.get(j));
                if( min  < minDiff ){
                    minDiff = min;
                }
            }
        } 
        return minDiff;
    }
    public void dfs(TreeNode root,List<Integer> list){
        if(root == null){
            return;
        }
        list.add(root.val);
        dfs(root.left,list);
        dfs(root.right,list);
    }
}