class Solution {
    public int numPrimeArrangements(int n) {
        // Step 1: Count how many prime numbers are in 1 to n
        int primeCount = 0;
        for (int i = 1; i <= n; i++) {
            if (isPrime(i)) {
                primeCount++;
            }
        }
        
        int nonPrimeCount = n - primeCount;
        long MOD = 1000000007L;
        
        // Step 2: Calculate (primeCount! * nonPrimeCount!) % MOD
        long primesFactorial = factorial(primeCount, MOD);
        long nonPrimesFactorial = factorial(nonPrimeCount, MOD);
        
        return (int) ((primesFactorial * nonPrimesFactorial) % MOD);
    }

    // Helper method to check if a number is prime
    private boolean isPrime(int num) {
        if (num <= 1) return false; // 1 is not prime
        for (int i = 2; i * i <= num; i++) { // Optimization: check only up to square root
            if (num % i == 0) return false;
        }
        return true;
    }

    // Helper method to calculate Factorial with Modulo
    private long factorial(int n, long mod) {
        long result = 1;
        for (int i = 2; i <= n; i++) {
            result = (result * i) % mod;
        }
        return result;
    }
}
