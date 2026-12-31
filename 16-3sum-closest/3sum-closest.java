class Solution {
    public int threeSumClosest(int[] nums, int target) {
        int closest = nums[0] + nums[1] + nums[2];
        Arrays.sort(nums);

        for (int i = 0; i < nums.length - 2; i++) {
            int Left = i + 1;
            int Right = nums.length - 1;

            while (Left < Right) {
                int Sum = nums[i] + nums[Left] + nums[Right];

                if (Math.abs(Sum - target) < Math.abs(closest - target)) {
                    closest = Sum;
                }

                if (Sum < target) {
                    Left++;
                } else if (Sum > target) {
                    Right--;
                } else {
                    return Sum;
                }
            }
        }

        return closest;
    }
}