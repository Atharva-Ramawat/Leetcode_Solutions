/**
 * Definition for a binary tree node.
 * type TreeNode struct {
 *     Val int
 *     Left *TreeNode
 *     Right *TreeNode
 * }
 */
func findMode(root *TreeNode) []int {
    counts := make(map[int]int)
    return dfs(root,counts)

}
func dfs(root *TreeNode,counts map[int]int) []int{
    if root == nil{
        return []int{}
    }
    counts[root.Val]++
    dfs(root.Left,counts)
    dfs(root.Right,counts)

    MaxFreq := 0
    result := []int{}

    for _,count := range counts{
        MaxFreq = max(MaxFreq , count)
    }

    for key,count :=range counts{
        if(MaxFreq == count){
            result = append(result,key)
        }
    }
    
    return result
}