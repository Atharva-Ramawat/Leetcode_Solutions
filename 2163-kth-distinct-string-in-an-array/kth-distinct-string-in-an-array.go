func kthDistinct(arr []string, k int) string {
    res := make(map[string]int)
    for i := range arr{
        res[arr[i]]++
    }
    count:=0
    for i:= range arr{
        if res[arr[i]]== 1{
            count++
            if count == k{
                return arr[i]
            }
        }
    }
    return ""
}