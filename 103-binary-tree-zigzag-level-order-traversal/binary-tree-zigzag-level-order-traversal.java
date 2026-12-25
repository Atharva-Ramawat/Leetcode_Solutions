class Solution {
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        List<List<Integer>> result = new ArrayList<>();
        Queue<TreeNode> queue = new LinkedList<>();

        if (root == null) {
            return result;
        }

        queue.offer(root);
        boolean leftToRight = true;

        while (!queue.isEmpty()) {
            int size = queue.size();
            List<Integer> list = new ArrayList<>(Collections.nCopies(size, 0));         for (int i = 0; i < size; i++) {
                TreeNode curr = queue.poll();

                
                int index = leftToRight ? i : size - 1 - i;
                list.set(index, curr.val);

                if (curr.left != null) {
                    queue.offer(curr.left);
                }

                if (curr.right != null) {
                    queue.offer(curr.right);
                }
            }
            result.add(list);
            leftToRight = !leftToRight; 
        }

        return result;
    }
}