class Solution {
    public int numEnclaves(int[][] grid) {
        int m=grid.length;
        int n=grid[0].length;
        boolean[][]visited=new boolean[m][n];
        for(int i=0;i<n;i++){
            if(grid[0][i]==1 && !visited[0][i]){
                visited[0][i]=true;
                dfs(grid,visited,0,i);
            }
            if(grid[m-1][i]==1 && !visited[m-1][i]){
                visited[m-1][i]=true;
                dfs(grid,visited,m-1,i);
            }
        }
        for(int i=0;i<m;i++){
            if(grid[i][0]==1 && !visited[i][0]){
                visited[i][0]=true;
                dfs(grid,visited,i,0);
            }
            if(grid[i][n-1]==1 && !visited[i][n-1]){
                visited[i][n-1]=true;
                dfs(grid,visited,i,n-1);
            }
        }
        int count=0;
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(!visited[i][j]&&grid[i][j]==1){
                    count++;
                }
            }
        }
        return count;
    }
    public void dfs(int[][]grid,boolean[][]visited,int row,int col){
        for(int i=0;i<grid.length;i++){
             if(row-1>=0 && !visited[row-1][col] && grid[row-1][col]==1){
                visited[row-1][col]=true;
                dfs(grid,visited,row-1,col);
            }
            if(row+1<grid.length && !visited[row+1][col] && grid[row+1][col]==1){
                visited[row+1][col]=true;
                dfs(grid,visited,row+1,col);
            }
            if(col-1>=0 && !visited[row][col-1] && grid[row][col-1]==1){
                visited[row][col-1]=true;
                dfs(grid,visited,row,col-1);
            }
            if(col+1<grid[0].length && !visited[row][col+1] && grid[row][col+1]==1){
                visited[row][col+1]=true;
                dfs(grid,visited,row,col+1);
            }
        }
    }
}