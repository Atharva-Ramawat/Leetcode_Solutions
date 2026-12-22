class Solution {
    public int minDeletion(String s, int k) {
        HashMap<Character ,Integer> freq = new HashMap<>();;
        int res =0;
        for(int i =0; i < s.length();i++){
            freq.put(s.charAt(i),freq.getOrDefault(s.charAt(i),0) +1);
        }
        while (freq.size() > k){
            

            char minChar = ' ';
            int minFreq = Integer.MAX_VALUE;

            for (char c : freq.keySet()) {
                if (freq.get(c) < minFreq) {
                    minFreq = freq.get(c);
                    minChar = c;
                }
            }
            res = res + freq.get(minChar);
            freq.remove(minChar);
            
        }
        return res;
    }
}