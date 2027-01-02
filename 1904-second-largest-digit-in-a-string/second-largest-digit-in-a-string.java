class Solution {
    public int secondHighest(String s) {
        List<Integer> nums= new ArrayList<>();

        for(int i=0;i<s.length();i++){
            if((s.charAt(i) >= 'A' && s.charAt(i)<= 'Z') || (s.charAt(i) >= 'a' && s.charAt(i)<= 'z')){
                continue;
            }else{
                nums.add(s.charAt(i) - '0');
            }
        }
        Collections.sort(nums);
        for(int i=nums.size()-2; i >=0 ; i--){
            
            if(!nums.get(i).equals(nums.get(i+1))){
                return nums.get(i);
            }
        }
        return -1;
    }
}