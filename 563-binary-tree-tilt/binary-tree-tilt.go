/**
 * Definition for a binary tree node.
 * type TreeNode struct {
 *     Val int
 *     Left *TreeNode
 *     Right *TreeNode
 * }
 */
func findTilt(root *TreeNode) int {
    result := []int{}
    tilt := tilting(root,result)
    sum := 0
    for _, val := range tilt{
        sum += val
    }
    return sum
}
func tilting(root *TreeNode, result []int)[]int{
    if root == nil{
        return result
    }

    leftSum := treeSum(root.Left)
    rightSum := treeSum(root.Right)

    tilt_val := leftSum - rightSum
    if tilt_val <0 {
        tilt_val = -tilt_val
    }

    result = append(result,tilt_val)

    result =tilting(root.Left,result)
    result = tilting(root.Right,result)
    
    return result
}
func treeSum(root *TreeNode)int{
    if root == nil{
        return 0
    }
    return root.Val + treeSum(root.Left) + treeSum(root.Right)
}