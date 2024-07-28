class Solution {
    public int maximumWealth(int[][] accounts) {
    
        int min =Integer.MIN_VALUE;
            for(int i=0;i<accounts.length;i++){
                int rowsum =0;
                    for(int j=0 ;j<accounts[i].length;j++) {
                        rowsum += accounts[i][j];
                    }

            if(rowsum>min){
                    min =rowsum;
            }
        }
            return min;
    
}

        }
    
