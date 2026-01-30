class Solution {
    public List<Integer> majorityElement(int[] nums) {
    List<Integer> result = new ArrayList<>();
        for(int i = 0 ;i < nums.length  ;i++){
            int count = 1;
            for(int j = i+1 ;j < nums.length;j++){
            if (nums[i] == nums[j]){
                count++;
            }  
            
        }
        if (count > nums.length / 3 && !result.contains(nums[i])) {
                result.add(nums[i]);
            }
            
        
    }
   return result;
    }
}
