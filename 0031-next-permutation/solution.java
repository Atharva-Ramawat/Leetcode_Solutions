class Solution {
    public void nextPermutation(int[] nums) {
        int n = nums.length;
        int breaking_pt_index = -1;
        
        for(int i = n - 2; i >= 0; i--){
            if(nums[i] < nums[i + 1]){
                breaking_pt_index = i;
                break; 
            }
        }
        if (breaking_pt_index == -1) {
            reverse(nums, 0, n - 1);
            return;
        }
        
               for(int j = n - 1; j > breaking_pt_index; j--){
            if(nums[j] > nums[breaking_pt_index]){
                int temp = nums[breaking_pt_index];
                nums[breaking_pt_index] = nums[j];
                nums[j] = temp;
                break;
            }
        }
        
        reverse(nums, breaking_pt_index + 1, n - 1);
    }
    

    private void reverse(int[] nums, int start, int end) {
        while(start < end) {
            int temp = nums[start];
            nums[start] = nums[end];
            nums[end] = temp;
            start++;
            end--;
        }
    }
}
