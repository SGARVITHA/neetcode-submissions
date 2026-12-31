// class Solution {
//     public List<List<Integer>> generate(int n) {
//         int[][] dp= new int[n][n];
//         List<List<Integer>> list = new ArrayList<>();
//         for(int i=0;i<n;i++){
//             List<Integer> currentRow = new ArrayList<>();
//             for(int j=0; j<=i; j++){
//                 if(j == 0 || i == j){
//                     dp[i][j] = 1;
//                 }
//                 else{dp[i][j] = dp[i-1][j-1] + dp[i-1][j];}
//                 currentRow.add(dp[i][j]);
//             }
//             list.add(currentRow);
//         }
//         return list;
//     }
// }
public class Solution {
    public List<List<Integer>> generate(int numRows) {
        int[][] memo = new int[numRows][numRows];
        List<List<Integer>> result = new ArrayList<>();

        for (int i = 0; i < numRows; i++) {
            List<Integer> row = new ArrayList<>();
            for (int j = 0; j <= i; j++) {
                row.add(getVal(i, j, memo));
            }
            result.add(row);
        }

        return result;
    }

    private int getVal(int i, int j, int[][] memo) {
        // Base case
        if (j == 0 || j == i) {
            return 1;
        }
        // Return cached result if already computed
        if (memo[i][j] != 0) {
            return memo[i][j];
        }
        // Compute, store in memo table, and return
        memo[i][j] = getVal(i - 1, j - 1, memo) + getVal(i - 1, j, memo);
        return memo[i][j];
    }
}
