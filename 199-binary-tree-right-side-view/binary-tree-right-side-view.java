class Solution {
    List<Integer> list = new ArrayList<>();

    public List<Integer> rightSideView(TreeNode root) {
        dfs(root, 0);
        return list;
    }

    void dfs(TreeNode root, int depth) {
        if (root == null) {
            return;
        }

        if (depth == list.size()) {
            list.add(root.val);
        }

        dfs(root.right, depth + 1);
        dfs(root.left, depth + 1);
    }
}