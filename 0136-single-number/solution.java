class Solution {
    public int singleNumber(int[] nums) {
        Set <Integer> hs = new HashSet<>();
        for(int num : nums){
            if(hs.contains(num)){
                hs.remove(num);
            }else{
                hs.add(num);
            }
        }
        return hs.iterator().next();
    }
}
