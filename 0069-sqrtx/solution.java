class Solution {
    public int mySqrt(int x) {
         if (x == 0) {
            return 0 ;
        }

        int start = 0;
        int end = x;
        double sqrt_of_x = Math.sqrt(x);

        while(start <= end){
            int mid = start + (end - start)/2 ;

            if (mid > sqrt_of_x) {
                end = mid - 1;
            }
            else if (mid < sqrt_of_x) {
                start = mid + 1 ;
            }
            else{
                return mid ;
            }
        }
        return end ;
    }
    }

