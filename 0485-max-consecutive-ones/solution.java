class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int count  = 0;
        int temp = 0;
        int len = nums.length;
        for(int i = 0 ; i < len ; i++){
            if(nums[i] == 1){
                count++;
            }
            if(nums[i]== 0){
                if (count >= temp){
                temp = count ;
                }
                count = 0;
            }
        }
        if (count >= temp){
            temp = count;
        }
        return temp;
    }
}
