class Solution {
    // Use the Boolean wrapper class so we can have null values (unvisited states)
    Boolean[][] memo;
    
    public boolean canPartition(int[] nums) {
        int sum = 0;
        for (int num : nums) {
            sum += num;
        }
        
        // If the sum is odd, it cannot be partitioned
        if (sum % 2 != 0) {
            return false;
        }
        
        int target = sum / 2;
        // Initialize our cache. Rows = indices, Columns = possible targets
        memo = new Boolean[nums.length][target + 1];
        
        // Start from index 0 looking for the full target
        return dfs(nums, 0, target);
    }
    
    private boolean dfs(int[] nums, int index, int target) {
        // Base Cases
        if (target == 0) return true;
        if (index >= nums.length || target < 0) return false;
        
        // Check Cache: If we've seen this exact state before, return the saved answer
        if (memo[index][target] != null) {
            return memo[index][target];
        }
        
        // Decision Tree: Include OR Exclude the current number
        boolean include = dfs(nums, index + 1, target - nums[index]);
        boolean exclude = dfs(nums, index + 1, target);
        
        // Save the result to our cache before returning
        memo[index][target] = include || exclude;
        
        return memo[index][target];
    }
}
