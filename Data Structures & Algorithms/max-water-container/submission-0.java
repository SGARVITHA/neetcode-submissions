class Solution {
    public int maxArea(int[] height) {
        int n = height.length;
        int maxwater=0;
        int i=0;
        int j=n-1;
        while(i<j){
            int containercap = Math.min(height[i],height[j]) * (j-i);
            maxwater = Math.max(maxwater, containercap);
            if(height[i] < height[j])i++;
            else{j--;}
        }
        return maxwater;
    }
}