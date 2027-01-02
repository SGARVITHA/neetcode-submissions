class Solution {
    public boolean canJump(int[] nums) {
        int n=nums.length;
        int maxreach = 0;
        for(int i=0;i<n;i++){
            if( i> maxreach)return false;
            maxreach = Math.max(maxreach , nums[i]+i);
            if(maxreach >=n)return true;
        }
        return true; 
    }
}