class Solution {
    private static final int MAX = 10_000_001;
    private static final boolean isPrime[] = new boolean[MAX];
    static{
        Arrays.fill(isPrime, true);
        isPrime[0] = false;
        isPrime[1] = false;
        
        for(int p = 2; p * p < MAX; p++){
            if(isPrime[p]){
                for(long i = p * p; i < MAX; i += p){
                    isPrime[(int)i] = false;
                }
            }
        }
    }
    
    public int longestGoodSubsequence(int[] nums) {
        int n = nums.length;
        int dp[] = new int[n];
        Arrays.fill(dp, 1);
        int ans = 1;
        
        for(int i = 1; i < n; i++){
            for(int j = 0; j < i; j++){
                long diff = Math.abs(nums[i] - nums[j]);
                if(isPrime[(int)diff]){
                    dp[i] = Math.max(dp[i], dp[j] + 1);
                }
            }
            ans = Math.max(ans, dp[i]);
        }
        
        return ans;
    }
}