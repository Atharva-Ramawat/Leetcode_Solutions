func canConstruct(ransomNote string, magazine string) bool {
    count_m := make(map[byte]int)
    for i:= range magazine{
        count_m[magazine[i]]++
    }
    for i:= range len(ransomNote){
        ch := ransomNote[i]

        if count_m[ch] == 0{
            return false
        }

        count_m[ch]--
    }
    return true
}
