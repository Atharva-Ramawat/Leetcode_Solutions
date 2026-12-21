func isValidBST(root *TreeNode) bool {
    return isValid(root, nil, nil)
}

func isValid(root *TreeNode, min *int, max *int) bool {
    if root == nil {
        return true
    }

    if root.Left != nil && root.Left.Val >= root.Val {
        return false
    }

    if root.Right != nil && root.Right.Val <= root.Val {
        return false
    }

    if min != nil && root.Val <= *min {
        return false
    }

    if max != nil && root.Val >= *max {
        return false
    }

    if !isValid(root.Left, min, &root.Val) {
        return false
    }

    if !isValid(root.Right, &root.Val, max) {
        return false
    }

    return true
}