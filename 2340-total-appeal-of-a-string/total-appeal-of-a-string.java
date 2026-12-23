class Solution {
    public long appealSum(String s) {
        int[] last = new int[26];
        Arrays.fill(last, -1);

        long count = 0;
        long appeal = 0;

        for (int i = 0; i < s.length(); i++) {
            int c = s.charAt(i) - 'a';

            appeal = appeal + (i - last[c]);

            last[c] = i;

            count = count + appeal;
        }

        return count;
    }
}