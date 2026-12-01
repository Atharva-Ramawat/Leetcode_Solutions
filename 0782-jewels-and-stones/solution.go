func numJewelsInStones(jewels string, stones string) int {
    map_stones:=make(map[byte]int)
    for i := range stones{
        map_stones[stones[i]]++
    }
    count :=0
    for ch, n := range map_stones{
        for i := range jewels{
            if jewels[i] == ch{
                count = count+n
            }
        }
    }
    return count
}
