class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb = new StringBuilder();

        for(int i=0;i<s.length();i++){
            if(i%2 == 0 ){
                sb.append(s.charAt(i));
            }
            if(i%2 == 1){
                int x = s.charAt(i) - '0';
                char shifted = (char)(s.charAt(i-1) + x);
                sb.append(shifted);
            }
        }
        return sb.toString();
    }
}