class Solution {
    public List<Integer> getRow(int rowIndex) {
        List<Integer> list = new ArrayList<>();
        int[][] dp = new int[rowIndex+1][rowIndex+1];
        for(int j=0;j<=rowIndex;j++){
            list.add(getval(rowIndex,j,dp));
        }
        return list;
    }
    public int getval(int i,int j,int[][] dp){
        if(j==0 || j==i){
            return 1;
        }
        if(dp[i][j]!=0){
            return dp[i][j];
        }
        dp[i][j] = getval(i-1,j-1,dp) + getval(i-1,j,dp);
        return dp[i][j];
    }
}