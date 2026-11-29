func removeDuplicates(nums []int) int {
     seen := make(map[int]bool)
     count :=0
     for _, i := range nums{
        if !seen[i]{
            seen[i] =true
            nums[count] =i 
            count++
        }
     }
     return count
}
