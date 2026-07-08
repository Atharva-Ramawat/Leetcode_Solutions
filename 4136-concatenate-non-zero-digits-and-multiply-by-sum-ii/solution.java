class Solution {
    public int[] sumAndMultiply(String s, int[][] queries) {
        int m = s.length();
        int MOD = 1_000_000_007;

        long[] sum = new long[m + 1];
        long[] val = new long[m + 1];
        int[] count = new int[m + 1];
        long[] pow10 = new long[m + 1];

        pow10[0] = 1;
        for (int i = 1; i <= m; i++) pow10[i] = (pow10[i - 1] * 10) % MOD;

        for (int i = 0; i < m; i++) {
            int digit = s.charAt(i) - '0';
            if (digit != 0) {
                sum[i + 1] = (sum[i] + digit) % MOD;
                count[i + 1] = count[i] + 1;
                // New Value = (Old Value * 10 + current digit) % MOD
                val[i + 1] = (val[i] * 10 + digit) % MOD;
            } else {
                sum[i + 1] = sum[i];
                count[i + 1] = count[i];
                val[i + 1] = val[i];
            }
        }

        int[] ans = new int[queries.length];
        for (int q = 0; q < queries.length; q++) {
            int L = queries[q][0];
            int R = queries[q][1];

            // 1. Get sum of non-zero digits in range [L, R]
            long rangeSum = (sum[R + 1] - sum[L] + MOD) % MOD;

            // 2. Get concatenated value in range [L, R]
            // Extract the part of 'val' corresponding to the range
            int nonZeroInRange = count[R + 1] - count[L];
            long rangeVal = (val[R + 1] - val[L] * pow10[nonZeroInRange] % MOD + MOD) % MOD;

            ans[q] = (int) ((rangeVal * rangeSum) % MOD);
        }
        return ans;
    }
}
