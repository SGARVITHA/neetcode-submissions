class Solution {
    public int[] twoSum(int[] nums, int target) {
        int n = nums.length;
        HashMap<Integer,Integer> a = new HashMap<>();
        for(int i=0;i<n;i++){
            int need = target - nums[i];
            if(a.containsKey(need)){
                return new int[] {a.get(need),i};
            }
            else{
                a.put(nums[i], i);
            }
        }
        return nums;
    }
}
