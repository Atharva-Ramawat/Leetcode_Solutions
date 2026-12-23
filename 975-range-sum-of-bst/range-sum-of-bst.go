/**
 * Definition for a binary tree node.
 * type TreeNode struct {
 *     Val int
 *     Left *TreeNode
 *     Right *TreeNode
 * }
 */
func rangeSumBST(root *TreeNode, low int, high int) int {

    return dfs(root, low, high)
}
func dfs(root *TreeNode, low int, high int)int {
    if root == nil{
        return 0
    }
    sum:=0
    if root.Val >= low && root.Val <= high {
        sum += root.Val
    }
    sum+= dfs(root.Left,low,high)
    sum+= dfs(root.Right,low,high)
    return sum
}