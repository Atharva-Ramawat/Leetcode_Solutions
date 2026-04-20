class Solution {
    public int maxDistance(int[] colors) {
        int n= colors.length-1;
        int max_dist = 0;
        for(int i = 0;i<=n;i++){
            if(colors[i] != colors[n]){
                max_dist = Math.max(max_dist,n-i) ;
                break ;
                }     
            }
            for(int i = n;i>=0;i--){
            if(colors[i] != colors[n]){
                max_dist = Math.max(max_dist,i-0) ;
                break ;
                }     
            }
            return max_dist;
        }
    }

