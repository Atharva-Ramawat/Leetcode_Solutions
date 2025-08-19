class Solution {
    public List<Integer> findDisappearedNumbers(int[] nums) {
         int i= 0;

        while (i < nums.length) {
            int correct_pos = nums[i] - 1;
            if (nums[i] != nums[correct_pos]) {
                swap(nums , i , correct_pos);
            }
            else{
                i++ ;
            }            
        }
        List<Integer> ans = new ArrayList<>();
         for(int index = 0 ;index < nums.length ;index++){
            if(nums[index] != index+1){
                ans.add(index +1);
            }
        }
        return ans;    
    }
     static void swap(int[] nums, int i, int correct_pos) {
        int temp = nums[i];
        nums[i] = nums[correct_pos];
        nums[correct_pos] = temp;
    }
}
