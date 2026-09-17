class Solution {
    public int[] countBits(int n) {
        int[] ans = new int[n + 1];
        ans[0] = 0; // Base case: 0 has zero set bits
        
        for (int i = 1; i <= n; i++) {
            // ans[i >> 1] gives the bit count of i / 2
            // (i & 1) adds 1 if i is odd, or 0 if i is even
            ans[i] = ans[i >> 1] + (i & 1);
        }
        
        return ans;
    }
}
