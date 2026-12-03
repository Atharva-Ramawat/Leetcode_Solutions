
func subarraySum(nums []int, k int) int {
    counts := make(map[int]int)
    counts[0] = 1

    sum := 0
    c := 0

    for _, n := range nums {
        sum += n

        c += counts[sum-k]

        counts[sum]++
    }

    return c
}

