class Solution {
    public boolean checkIfPangram(String sentence) {
        if(sentence.length() < 26){
            return false;
        }
        for(int i = 65, j = 97; i <= 90 && j <= 122; i++, j++){
            boolean matched = false;
            
            for(int r =0;r<sentence.length();r++){ 
                if((int) sentence.charAt(r) == i || (int) sentence.charAt(r) == j){
                    matched = true;
                    break;
                }
            }
            if(!matched){
                return false;
            }
        }
        return true;
    }
}
