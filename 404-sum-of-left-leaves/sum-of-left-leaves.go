func sumOfLeftLeaves(root *TreeNode) int {
    return dfs(root)
}

func dfs(root *TreeNode) int {
    if root == nil {
        return 0
    }

    count := 0

    // Check if the left child is a leaf
    if root.Left != nil &&
        root.Left.Left == nil &&
        root.Left.Right == nil {
        count += root.Left.Val
    }

    // Recursively calculate sums from both subtrees
    count += dfs(root.Left)
    count += dfs(root.Right)

    return count
}