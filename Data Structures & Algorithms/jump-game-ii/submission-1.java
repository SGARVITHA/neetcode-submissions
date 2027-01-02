class Solution {
    public int jump(int[] nums) {
        int n = nums.length;
        int maxreach = 0;
        int curend = 0;
        int jump = 0;
        for(int i=0 ;i<n-1 ;i++){
            maxreach = Math.max(maxreach, nums[i]+i);
            if(i == curend){
                jump++;
                curend = maxreach;
            }
        }
        return jump;
    }
}
