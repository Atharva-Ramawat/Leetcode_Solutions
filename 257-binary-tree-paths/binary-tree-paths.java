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
    public List<String> binaryTreePaths(TreeNode root) {
        List<String> result = new ArrayList<>();
        StringBuilder sb= new StringBuilder();
        if(root == null){
            return result;
        }
        dfs(root,sb,result);
        return result;
    }
    public void dfs(TreeNode root,StringBuilder sb,List<String> result){
        if(root == null){
            return ;
        }
        int len = sb.length();
        if(sb.length() > 0){
            sb.append("->");
        }
        String curr_val = String.valueOf(root.val);
        sb.append(curr_val);
        
        if(root.left==null && root.right == null){
            String s = sb.toString();
            result.add(s);
        }else{
            dfs(root.left,sb,result);
            dfs(root.right,sb,result);
        }
        sb.setLength(len);
    }
}