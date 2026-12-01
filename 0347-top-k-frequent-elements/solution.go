func topKFrequent(nums []int, k int) []int {
    Counts := make(map[int]int)

    for _, i := range nums{
        Counts[i]++
    }
    var arr []int
    for j := 0; j < k; j++ {
        max_count := 0
        max_key := 0
        for key,n := range Counts{
            if n > max_count{
                max_count = n
                max_key = key
            }
        }
        arr = append(arr, max_key)
        delete(Counts, max_key)
    }
    
    
    return arr
}
