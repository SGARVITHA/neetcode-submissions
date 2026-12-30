class Solution {
    public int climbStairs(int n) {
        int[] dp=new int[n];
        Arrays.fill(dp,-1);
        return recurse(0, n, dp);
    }

    public int recurse(int stepIndex, int n,int[] dp) {

        if (stepIndex == n)
            return 1; // reached destination

        if (stepIndex > n)
            return 0; // invalid path
        if(dp[stepIndex]!=-1){
            return dp[stepIndex];
        }
        int oneStep = recurse(stepIndex + 1, n,dp);
        int twoSteps = recurse(stepIndex + 2, n,dp);

        dp[stepIndex]= oneStep + twoSteps;
        return dp[stepIndex];
    }
}
