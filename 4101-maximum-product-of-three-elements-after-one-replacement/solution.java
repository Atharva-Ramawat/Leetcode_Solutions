class Solution {
    public long maxProduct(int[] nums) {
        for(int i =0;i < nums.length;i++){
            if(nums[i] < 0){
                nums[i] = nums[i] * -1;
            }
        }
        long first =0;
        long second =0;
        for(int i =0;i < nums.length;i++){
            if(nums[i] >= first){
                second = first;
                first = nums[i];
            }else if(nums[i] > second){
                second = nums[i];
            }
        }
        long res = first * second *100000L;
        return res;
    }
}

