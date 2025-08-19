class Solution {
    public int findDuplicate(int[] nums) {
         int i= 0;

        while (i < nums.length) {
            if (nums[i] != i+1){
            int correct_pos = nums[i] - 1;
            if (nums[i] != nums[correct_pos]) {
                swap(nums , i , correct_pos);
            }
            else{
                return nums[i] ;
            }    
              
        }
        else{
                i++ ;
            }        
        }
        return -1;
    }
     static void swap(int[] nums, int i, int correct_pos) {
        int temp = nums[i];
        nums[i] = nums[correct_pos];
        nums[correct_pos] = temp;
    }
}
