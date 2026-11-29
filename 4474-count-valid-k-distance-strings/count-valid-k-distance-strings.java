class Solution {
    public int countValidStrings(int n, int k) {
        long MOD = 1_000_000_007L;

        long firstk = mathPow(26, k, MOD);
        long remaining = mathPow(25, n - k, MOD);

        return (int) ((firstk * remaining) % MOD);
    }

    public long mathPow(long base, long exp, long mod){
        long result = 1;
        base %= mod;
        while(exp > 0){
            if((exp & 1) == 1){
                result = (result * base) % mod;
            }
            base = (base * base) % mod;
            exp >>= 1;
        }

        return result;
    }
    
}