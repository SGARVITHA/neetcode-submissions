class Solution {
    public int orangesRotting(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        Queue<int[]> q=findrot(n,m,grid);
        return bfs(n,m,q,grid);
    }
    public Queue<int[]> findrot(int n,int m,int[][] grid){
        Queue<int[]> q=new LinkedList<>();
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(grid[i][j]==2){
                    q.add(new int[]{i,j});
                }
            }
        }
        return q;
    }
    public int bfs(int n,int m,Queue<int[]> q,int[][] grid){
        int minutes=0;
        while(!q.isEmpty()){
            int size = q.size();
            boolean isrotted = false;
            for(int j=0;j<size;j++){
                int[] cur = q.poll();
                int row = cur[0];
                int col = cur[1];
                int[] dr = {-1,0,1,0};
                int[] dc = {0,-1,0,1};
                for(int i=0; i<4; i++){
                    int newrow = row + dr[i];
                    int newcol = col + dc[i];
                    if(newrow>=0 && newrow<n && newcol>=0 && newcol<m){
                        if(grid[newrow][newcol]==1){
                            q.add(new int[]{newrow,newcol});
                            grid[newrow][newcol]=2;
                            isrotted=true;

                        }
                    }
                }
            }
            if(isrotted)minutes++;
        }
        if(!checklast(n,m,grid))return -1;
        return minutes;
    }
    public boolean checklast(int n,int m,int[][] grid){
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(grid[i][j]==1){
                    return false;
                }
            }
        }
        return true;
    }
}