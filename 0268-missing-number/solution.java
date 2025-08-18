class Solution {
    public int missingNumber(int[] nums) {
        int i = 0;

        while (i < nums.length) {
            int correct_pos = nums[i];

            if (nums[i] < nums.length && nums[i] != nums[correct_pos]) {
                swap(i, nums, correct_pos);
            }
            else {
                i++;
            }
        }
        for(int index = 0 ;index < nums.length ;index++){
            if(nums[index] != index){
                return index;
            }   
    }
    return nums.length;
}
    

    static void swap(int first, int[] arr, int second) {
        int temp = arr[first];
        arr[first] = arr[second];
        arr[second] = temp;

    }
    }

