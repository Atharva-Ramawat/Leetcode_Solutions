class Solution(object):
    def groupAnagrams(self, strs):
        """
        :type strs: List[str]
        :rtype: List[List[str]]
        """
        anagram_map={}
        for s in strs:
            sorted_key=tuple(sorted(s))

            if sorted_key not in anagram_map:
                anagram_map[sorted_key]=[]

            anagram_map[sorted_key].append(s)

        return list(anagram_map.values())
        
