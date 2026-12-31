class Solution {
    public int numTrees(int n) {
        int[] dp = new int[n+1];
        return finduniquebst(n,dp);
    }
    public int finduniquebst(int n,int[] dp){
        if(n==0 || n==1){
            return 1;
        }
        if(dp[n]!=0){
            return dp[n];
        }
        int total = 0;
        for(int i=1;i<=n;i++){
            total += finduniquebst(i - 1,dp) * finduniquebst(n-i ,dp);
        }
        dp[n] = total; 
        return dp[n];
    }
}