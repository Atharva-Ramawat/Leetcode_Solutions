
class Solution {
    public void moveZeroes(int[] nums) {
        int count = 0 ;
        int len = nums.length;
        List<Integer> list = new ArrayList<>();
        for (int n : nums) {
            if(n != 0){
                 list.add(n);
                count ++;
            }
            }
            int no_of_zero = len - count;

        for(int i =0;i<no_of_zero;i++){
            list.add(0);
        }
        for(int i = 0; i < len;i++){
            nums[i]= list.get(i);
        }
    }
}
       
  
