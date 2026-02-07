class Solution {
    public int minimumDeletions(String s) {
        int count=0;
        char chars[] = s.toCharArray();
        int count_b=0;
        for(int i = 0 ; i< chars.length;i++){
            if(chars[i]=='b'){
                count_b++;
            }
            else if (chars[i]=='a'){
                if(count_b > 0){
                    count++;
                    count_b--;
                }
            }
        }
        return count;
        }
    }

