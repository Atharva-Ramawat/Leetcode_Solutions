class Solution {
    public int maxArea(int[] height) {
        int left = 0;
        int right = height.length-1;
        int count =0;
        while(left < right ){
            if (height[left] <= height[right]){
                int mul1 = height[left] * (right - left);
                if(mul1 > count){
                    count = mul1;
                }
                left++;
            }
            else{
                int mul2 = height[right] *  (right - left);
                if(mul2 > count){
                    count = mul2;
                }
                right--;
            }
        }
        return count;
    }
}