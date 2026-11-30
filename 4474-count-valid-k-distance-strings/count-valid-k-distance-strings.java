class Solution {
    private final long MOD = 1000000007L;
    public int countValidStrings(int n, int k) {
        if(n < k || k < 0){
            return 0;
        }
        long nonCheck = power(26, k);
        long check = power(25, n-k);
        return (int)((check * nonCheck) % MOD);
    }

    private long power(long base, long exp){
        long result = 1;
        base %= MOD;
        while(exp > 0){
            if((exp & 1) == 1){
                result = (result * base) % MOD;
            }
            base = (base * base) % MOD;
            exp >>= 1;
        }
        return result;  
    }
}