class Solution {
    public int[] getConcatenation(int[] nums) {
        int n = nums.length;
        int[] dp = new int[2 * n]; 

        for (int i = 0; i < n; i++) { 
            dp[i] = nums[i];        
            dp[i + n] = nums[i];    
        }
        
        return dp;
    }
}
