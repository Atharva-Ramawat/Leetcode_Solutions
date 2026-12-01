func isIsomorphic(s string, t string) bool {
    if len(s) != len(t) {
        return false
    }

    mapST := make(map[byte]byte)
    mapTS := make(map[byte]byte)

    for i := 0; i < len(s); i++ {

        if mapST[s[i]] != 0 && mapST[s[i]] != t[i] {
            return false
        }

        if mapTS[t[i]] != 0 && mapTS[t[i]] != s[i] {
            return false
        }

        mapST[s[i]] = t[i]
        mapTS[t[i]] = s[i]
    }

    return true
}
