/*
// Definition for a Node.
class Node {
    public int val;
    public List<Node> children;

    public Node() {}

    public Node(int _val) {
        val = _val;
    }

    public Node(int _val, List<Node> _children) {
        val = _val;
        children = _children;
    }
};
*/

class Solution {
    int max_depth=0;
    public int maxDepth(Node root) {
        
        int depth = 1;
        dfs(root,depth);
        return max_depth;
    }
    public void dfs(Node root,int depth){
        if(root == null){
            return ;
        }
        
        if(root.children == null || root.children.isEmpty()){
            max_depth = Math.max(depth,max_depth);
            return;
        }
        
        
        for (Node child : root.children){
            dfs(child,depth+1);
        }
        
    }
}