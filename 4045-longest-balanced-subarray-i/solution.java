class Solution {
    public int longestBalanced(int[] nums) {
        int maxLen = 0;
        int n = nums.length;

        for (int i =0; i < n; i++) {
            HashSet<Integer> seen = new HashSet<>();
            int evenCount = 0;
            int oddCount = 0;

            for (int j = i; j <n;j++) {
                if (seen.add(nums[j])) {
                    if (nums[j] % 2 == 0) {
                        evenCount++;
                    } else {
                        oddCount++;
                    }
                }

                if (evenCount == oddCount) {
                    maxLen = Math.max(maxLen, j - i + 1);
                }
            }
        }
        return maxLen;
    }
}
