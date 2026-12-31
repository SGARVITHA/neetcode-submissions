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
class Solution {
    public List<List<Integer>> generate(int n) {
        List<List<Integer>> list = new ArrayList<>();
        
        for (int i = 0; i < n; i++) {
            List<Integer> currentRow = new ArrayList<>();
            for (int j = 0; j <= i; j++) {
                if (j == 0 || i == j) {
                    currentRow.add(1);
                } else {
                    int val = list.get(i - 1).get(j - 1) + list.get(i - 1).get(j);
                    currentRow.add(val);
                }
            }
            list.add(currentRow);
        }
        return list;
    }
}
