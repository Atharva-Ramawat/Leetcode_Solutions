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
    public int kthSmallest(TreeNode root, int k) {
        List<Integer> list = new ArrayList<>();
        InsertVal(root,list);
        Collections.sort(list);
        return list.get(k-1);
    }
    public void InsertVal(TreeNode root,List<Integer> list){
        if(root == null){
            return ;
        }
        list.add(root.val);
        InsertVal(root.left,list);
        InsertVal(root.right,list);
    }
}