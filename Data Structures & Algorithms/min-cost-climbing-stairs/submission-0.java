class Solution {
    public int minCostClimbingStairs(int[] cost) {
        int n=cost.length;
        int[] dp = new int[n];
        Arrays.fill(dp,-1);
        int start0cost = recurse(0,n,dp,cost);
        int start1cost = recurse(1,n,dp,cost);
        return Math.min(start0cost,start1cost);
    }
    public int recurse(int start, int n,int[] dp,int[] cost){
        if(start==n){
            return 0;
        }
        if(start> n){
            return 0;
        }
        if(dp[start]!=-1){
            return dp[start];
        }
        int step1 = cost[start] + recurse(start+1,n,dp,cost);
        int step2 = cost[start] + recurse(start+2,n,dp,cost);
        dp[start]=Math.min(step1,step2);
        return dp[start];
    }
}