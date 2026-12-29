class Solution {
    public boolean isPalindrome(String s) {
        StringBuilder sb = new StringBuilder();
        for(int i =0;i<s.length();i++){
            if ((s.charAt(i) >= 'A' && s.charAt(i) <= 'Z') || (s.charAt(i) >= 'a' && s.charAt(i) <= 'z') || (s.charAt(i) >= '0' && s.charAt(i) <= '9')){
                sb.append(Character.toLowerCase(s.charAt(i)));
            }
        }
        int len = sb.length();
        int left = 0;
        int right = len -1;
        while(left < right){
            if(sb.charAt(left) == sb.charAt(right)){
                left++;
                right--;
            }else{
                return false;
            }
        }
        return true;

    }
}