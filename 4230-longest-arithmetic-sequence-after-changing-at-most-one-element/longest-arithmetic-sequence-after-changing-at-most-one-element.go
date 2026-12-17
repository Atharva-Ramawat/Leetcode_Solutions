
func longestArithmetic(nums []int) int {
    n := len(nums)

    left := make([]int, n)
    right := make([]int, n)

    // Longest arithmetic subarray ending at i
    left[0] = 1
    for i := 1; i < n; i++ {
        left[i] = 2

        if i >= 2 && nums[i]-nums[i-1] == nums[i-1]-nums[i-2] {
            left[i] = left[i-1] + 1
        }
    }

    // Longest arithmetic subarray starting at i
    right[n-1] = 1
    for i := n - 2; i >= 0; i-- {
        right[i] = 2

        if i+2 < n && nums[i+1]-nums[i] == nums[i+2]-nums[i+1] {
            right[i] = right[i+1] + 1
        }
    }

    ans := 2

    // Try replacing each element
    for i := 0; i < n; i++ {

        // Extend from the left
        if i > 0 {
            ans = max(ans, left[i-1]+1)
        }

        // Extend from the right
        if i < n-1 {
            ans = max(ans, right[i+1]+1)
        }

        // Connect both sides
        if i > 0 && i < n-1 {
            sum := nums[i-1] + nums[i+1]

            if sum%2 == 0 {
                d := (nums[i+1] - nums[i-1]) / 2

                l, r := 1, 1

                if i >= 2 && nums[i-1]-nums[i-2] == d {
                    l = left[i-1]
                }

                if i+2 < n && nums[i+2]-nums[i+1] == d {
                    r = right[i+1]
                }

                ans = max(ans, l+1+r)
            }
        }
    }

    return min(ans, n)
}
