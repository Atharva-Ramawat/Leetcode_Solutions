func toggleLightBulbs(bulbs []int) []int {
    list := []int{}
    counts := make(map[int]bool)

    for _, bulb := range bulbs{
        counts[bulb] = !counts[bulb]
    }

    for key,value := range counts{
        if value{
            list = append(list,key)
        }
    }
    

    sort.Ints(list)
    return list
}