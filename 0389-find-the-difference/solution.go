func findTheDifference(s string, t string) byte {
    if len(s) == 0{
        return t[0]
    }
    Count_s:= make(map[byte]int)
    for i := range s{
        Count_s[s[i]]++
    }
    for i := range t{
        Count_s[t[i]]--
    }
    
    for b, n:= range Count_s{
          if n < 0 {
        return b
    }
    }
    return 't'
}
