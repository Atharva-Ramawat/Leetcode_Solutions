class Solution {
    public boolean isPalindrome(int x) {
        int digit;
        int temp1 = x;
        int reversed_no=0;
        while(x > 0){
             digit = x %10;
             reversed_no = (reversed_no *10) + digit;
             x = x / 10;
        }

        if (reversed_no == temp1) {
            return true;
        }
        return false;
    }
}
