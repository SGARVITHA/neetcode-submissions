class Solution {
    public int[] countBits(int n) {
        int[] dp = new int[n+1];
        Arrays.fill(dp,-1);
        dp[0]=0;
        for(int i=1;i<=n;i++){
            bits(i,dp);
        }
        return dp;
    }public int bits(int n,int[] dp){
        if(n==0){
            return 0;
        }
        if(dp[n]!=-1){
            return dp[n];
        }
        dp[n] = bits(n >> 1, dp)+(n&1);
        return dp[n];
    }
}