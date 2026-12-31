class Solution {
    public int numIslands(char[][] grid) {
        return findisland(grid);  
    }
    public int findisland(char[][] grid){
        int n = grid.length;
        int m = grid[0].length;
        int count = 0;
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(grid[i][j]=='1'){
                    count++;
                    dfs(i,j,n,m,grid);
                }
            }
        }
        return count;
    } 
    // public int bfs(char[][] grid){
    //     Queue<char[]> q = new LinkedList<>();
    //     int n = grid.length;
    //     int m = grid[0].length;
    //     boolean[][] visited=new boolean[n][m];
    // }
    public void dfs(int currow,int curcol,int n,int m,char[][] grid){
        int[] dr = {-1,0,1,0};
        int[] dc = {0,-1,0,1};
        for(int i=0;i<4;i++){
            int nr = dr[i] + currow;
            int nc = dc[i] + curcol;
            if(nr<n && nr>=0 && nc>=0 && nc<m && grid[nr][nc]=='1'){
                grid[nr][nc]=0;
                dfs(nr,nc,n,m,grid);
            }
        }
    }
}
