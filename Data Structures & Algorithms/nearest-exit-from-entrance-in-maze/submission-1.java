
class Solution {
    public int nearestExit(char[][] maze, int[] entrance) {
       return bfs(maze, entrance);
    }
    public int bfs(char[][] maze, int[] entrance){
        Queue<int[]> q = new LinkedList<>();
        boolean[][] visited = new boolean[maze.length][maze[0].length];
        q.add(new int[] {entrance[0],entrance[1],0});
        visited[entrance[0]][entrance[1]] = true;
        while(!q.isEmpty()){
            for(int j=0;j<q.size();j++){
                int[] dr =new int[] {-1,0,1,0};
                int[] dc =new int[] {0,-1,0,1};
                int[] cur =q.poll();
                int row = cur[0];
                int col = cur[1];
                int steps =cur[2];
                int n = maze.length;
                int m = maze[0].length;
                boolean isborder = (row==0 || row==n-1 || col==0 || col==m-1);
                boolean isentrance=(row==entrance[0] && col==entrance[1]);
                if(isborder && !isentrance){
                    return steps;
                }
                for(int i = 0; i<4; i++){
                    int newrow = row + dr[i];
                    int newcol = col + dc[i];
                    if( newrow>=0 && newrow<n && newcol>=0 && newcol<m){
                        if(maze[newrow][newcol]=='.' && !visited[newrow][newcol]){
                            q.add(new int[] {newrow,newcol,steps+1});
                            visited[newrow][newcol] = true;
                        }
                    }
                }
            }
        }
        return -1;
    } 
}