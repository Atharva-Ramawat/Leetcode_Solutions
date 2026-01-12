class Solution {
    public int reverse(int x) {

        long ans = 0;

        if (x < 0) {
            String s = String.valueOf(x).substring(1);
            
            String rev = new StringBuilder(s).reverse().toString();
            ans = Long.parseLong(rev);
            ans = -ans;
        } 
        else {
            String s = Long.toString(x);
            String rev = new StringBuilder(s).reverse().toString();
            ans = Long.parseLong(rev);
        }

        if (ans > Integer.MAX_VALUE || ans < Integer.MIN_VALUE) {  
            return 0;
        }

        return (int) ans;
    }
}
