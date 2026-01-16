class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums);
        
        List<List<Integer>> result = new ArrayList<>();

        // Step 2: Loop through the array, but stop 2 elements before the end
        for (int i = 0; i < nums.length - 2; i++) {
            
            // Optimization: Skip duplicate 'i' values to avoid duplicate triplets
            if (i > 0 && nums[i] == nums[i - 1]) {
                continue;
            }

            // Step 3: Set up two pointers
            int left = i + 1;
            int right = nums.length - 1;

            while (left < right) {
                int sum = nums[i] + nums[left] + nums[right];

                if (sum == 0) {
                    // Found a valid triplet!
                    result.add(Arrays.asList(nums[i], nums[left], nums[right]));

                    // Step 4: Skip duplicate 'left' and 'right' values
                    // This prevents finding the same triplet again (e.g., [-1, 0, 1])
                    while (left < right && nums[left] == nums[left + 1]) left++;
                    while (left < right && nums[right] == nums[right - 1]) right--;

                    // Move both pointers inward
                    left++;
                    right--;
                } 
                else if (sum < 0) {
                    // Sum is too small -> we need larger numbers -> move Left forward
                    left++;
                } 
                else {
                    // Sum is too big -> we need smaller numbers -> move Right backward
                    right--;
                }
            }
        }
        return result;
    }
}
