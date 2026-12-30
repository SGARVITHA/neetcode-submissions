class Solution {
    public int rob(int[] nums) {
        int n = nums.length;
        int[] dp = new int[n];
        Arrays.fill(dp, -1);
        return houserob(0, n, nums ,dp);

    }
    public int houserob(int start, int n, int[] nums,int[] dp){
        if(start>=n){
            return 0;
        }
        if(dp[start]!=-1){
            return dp[start];
        }
        int next2 = nums[start] + houserob(start+2, n,nums,dp);
        int next1 = 0 +  houserob(start+1, n,nums,dp);
        dp[start] = Math.max(next1,next2);
        return dp[start];
    }
}
