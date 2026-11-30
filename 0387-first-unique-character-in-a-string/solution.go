func firstUniqChar(s string) int {
    counts := make(map[byte]int)

    for i := range s{
        counts[s[i]]++
    }
    for i := range s{
        if counts[s[i]] == 1{
            return i
        }
    }
    return -1
}
