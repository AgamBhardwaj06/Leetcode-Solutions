class Pair{
    int row;
    int col;
    int time;
    public Pair(int row,int col,int time){
        this.row=row;
        this.col=col;
        this.time=time;
    }
}
class Solution {
    int res=0;
    int fresh=0;
    public int orangesRotting(int[][] grid) {
    boolean[][]visited=new boolean[grid.length][grid[0].length];
    Queue<Pair>qu=new LinkedList<>();
        for(int i=0;i<grid.length;i++){
            for(int j=0;j<grid[0].length;j++){
                if(grid[i][j]==2 && !visited[i][j]){
                    qu.offer(new Pair(i,j,0));
                    visited[i][j]=true;
                }
                else if (grid[i][j] == 1) {
                    fresh++;
                }
            }
        }
        bfs(grid,visited,qu);
        if(fresh!=0)return -1;
        return res;
    }
    public void bfs(int[][]grid,boolean[][]visited,Queue<Pair>qu){
        while(!qu.isEmpty()){
            Pair p=qu.poll();
            res=Math.max(res,p.time);
             if(p.row+1<grid.length && grid[p.row+1][p.col]==1 && !visited[p.row+1][p.col]){
                grid[p.row+1][p.col]=2;
                qu.offer(new Pair(p.row+1,p.col,p.time+1));
                visited[p.row+1][p.col]=true;
                fresh--;
            }
            if(p.row-1>=0 && grid[p.row-1][p.col]==1 &&  !visited[p.row-1][p.col]){
                grid[p.row-1][p.col]=2;
                qu.offer(new Pair(p.row-1,p.col,p.time+1));
                visited[p.row-1][p.col]=true;
                fresh--;
            }
            if(p.col+1<grid[0].length && grid[p.row][p.col+1]==1 &&  !visited[p.row][p.col+1]){
                grid[p.row][p.col+1]=2;
                qu.offer(new Pair(p.row,p.col+1,p.time+1));
                visited[p.row][p.col+1]=true;
                fresh--;
            }
            if(p.col-1>=0 && grid[p.row][p.col-1]==1 &&  !visited[p.row][p.col-1]){
                grid[p.row][p.col-1]=2;
                qu.offer(new Pair(p.row,p.col-1,p.time+1));
                visited[p.row][p.col-1]=true;
                fresh--;
            }
        }
    }
}