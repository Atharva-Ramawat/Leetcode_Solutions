/**
 * Definition for a binary tree node.
 * type TreeNode struct {
 *     Val int
 *     Left *TreeNode
 *     Right *TreeNode
 * }
 */
import "math"
func minDiffInBST(root *TreeNode) int {
    list := []int{}
    list = dfs(root,list)

    minDiff := math.MaxInt

    for i := range len(list) -1{
        min := list[i+1] - list[i]
        if min < minDiff{
            minDiff = min;
        }
    }
    return minDiff
     
}
func dfs(root *TreeNode, list []int)[]int{
    if root == nil{
        return list
    }

    list = dfs(root.Left,list)
    list = append(list, root.Val)
    list = dfs(root.Right,list)
    return list
}