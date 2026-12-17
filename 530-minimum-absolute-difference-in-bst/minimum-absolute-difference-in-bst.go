/**
 * Definition for a binary tree node.
 * type TreeNode struct {
 *     Val int
 *     Left *TreeNode
 *     Right *TreeNode
 * }
 */
func getMinimumDifference(root *TreeNode) int {
    if root == nil{
        return 0
    }
    arr := []int{}

    arr = ConvertInArray(root,arr)
    sort.Ints(arr)
    minDiff := math.MaxInt

    for i := range len(arr)-1 {
        diff := arr[i+1] - arr[i]
        minDiff = min(minDiff,diff)
    }

    return minDiff
}
func ConvertInArray(root *TreeNode,arr []int)[]int{
    if root == nil{
        return arr
    }
    arr = append(arr,root.Val)
    arr =ConvertInArray(root.Left,arr)
    arr =ConvertInArray(root.Right,arr)

    return arr
}