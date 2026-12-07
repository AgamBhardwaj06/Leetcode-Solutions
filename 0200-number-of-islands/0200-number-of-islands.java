class Pair{
    int row;
    int col;
    public Pair(int row,int col){
        this.row=row;
        this.col=col;
    }
}
class Solution {
    public int numIslands(char[][] grid) {
        boolean[][]visited=new boolean[grid.length][grid[0].length];
        int count=0;
        for(int i=0;i<grid.length;i++){
            for(int j=0;j<grid[i].length;j++){
                if(grid[i][j]=='1'&& visited[i][j]==false){
                    bfs(grid,visited,i,j);
                    count++;
                }
            }
        }
        return count;
    }
    public void bfs(char[][] grid,boolean[][]visited,int row,int col){
        Queue<Pair>qu=new LinkedList<>();
        qu.offer(new Pair(row,col));
        visited[row][col]=true;
        while(!qu.isEmpty()){
            Pair p=qu.poll();
            if( p.row-1>=0 && grid[p.row-1][p.col]=='1'&&!visited[p.row-1][p.col]){
                qu.offer(new Pair(p.row-1,p.col));
                visited[p.row-1][p.col]=true;
            }
            if( p.row+1<grid.length && grid[p.row+1][p.col]=='1'&&!visited[p.row+1][p.col]){
                qu.offer(new Pair(p.row+1,p.col));
                visited[p.row+1][p.col]=true;
            }
            if( p.col-1>=0 && grid[p.row][p.col-1]=='1'&&!visited[p.row][p.col-1]){
                qu.offer(new Pair(p.row,p.col-1));
                visited[p.row][p.col-1]=true;
            }
            if( p.col+1<grid[0].length && grid[p.row][p.col+1]=='1'&&!visited[p.row][p.col+1]){
                qu.offer(new Pair(p.row,p.col+1));
                visited[p.row][p.col+1]=true;
            }
            // if( (p.col-1>=0 && p.row-1>=0) && grid[p.row-1][p.col-1]=='1'&&!visited[p.row-1][p.col-1]){
            //     qu.offer(new Pair(p.row-1,p.col-1));
            //     visited[p.row-1][p.col-1]=true;
            // }
            // if( (p.col+1<grid[0].length && p.row+1<grid.length) && grid[p.row+1][p.col+1]=='1'&&!visited[p.row+1][p.col+1]){
            //     qu.offer(new Pair(p.row+1,p.col+1));
            //     visited[p.row+1][p.col+1]=true;
            // }
            // if( (p.col+1<grid[0].length && p.row-1>=0) && grid[p.row-1][p.col+1]=='1'&&!visited[p.row-1][p.col+1]){
            //     qu.offer(new Pair(p.row-1,p.col+1));
            //     visited[p.row-1][p.col+1]=true;
            // }
            // if( (p.col-1>=0 && p.row+1<grid.length) && grid[p.row+1][p.col-1]=='1'&&!visited[p.row+1][p.col-1]){
            //     qu.offer(new Pair(p.row+1,p.col-1));
            //     visited[p.row+1][p.col-1]=true;
            // }
        }
    }
}