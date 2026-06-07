class Solution {
    public TreeNode createBinaryTree(int[][] descriptions) {

        java.util.Map<Integer, TreeNode> nodeMap = new java.util.HashMap<>();

        java.util.Set<Integer> isChild = new java.util.HashSet<>();

        for (int i = 0; i < descriptions.length; i++) {
            int parentVal = descriptions[i][0];
            int childVal = descriptions[i][1];
            int isLeft = descriptions[i][2];

            TreeNode parent = nodeMap.computeIfAbsent(parentVal, k -> new TreeNode(k));
            TreeNode child = nodeMap.computeIfAbsent(childVal, k -> new TreeNode(k));

            if (isLeft == 1) {
                parent.left = child;
            } else {
                parent.right = child;
            }
            isChild.add(childVal);
        }

        for (int val : nodeMap.keySet()) {
            if (!isChild.contains(val)) {
                return nodeMap.get(val);
            }
        }

        return null;
    }
}
