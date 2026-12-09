class Solution {
    public int[][] updateMatrix(int[][] mat) {
        boolean[][] visited=new boolean[mat.length][mat[0].length];
        int [][]res=new int[mat.length][mat[0].length];
        Queue<int[]>qu=new LinkedList<>();
        for(int i=0;i<mat.length;i++){
            for(int j=0;j<mat[0].length;j++){
                if(mat[i][j]==0){
                    qu.offer(new int[]{i,j,0});
                    visited[i][j]=true;
                }
                else{
                    res[i][j]=1;
                }
            }
        }
        bfs(mat,res,visited,qu.peek()[0],qu.peek()[1],qu.peek()[2],qu);
        return res;
    }
    public void bfs(int[][]mat ,int[][]res,boolean[][]visited,int row,int col,int dist, Queue<int[]>qu){

        while(!qu.isEmpty()){
            int[]curr=qu.poll();
            int r=curr[0];
            int c=curr[1];
            int d=curr[2];
            res[r][c]=d;
            if(r-1>=0 && !visited[r-1][c]){
                visited[r-1][c]=true;
                qu.offer(new int[]{r-1,c,d+1});
            }
            if(c-1>=0 && !visited[r][c-1]){
                visited[r][c-1]=true;
                qu.offer(new int[]{r,c-1,d+1});
            }
            if(r+1<mat.length && !visited[r+1][c]){
                visited[r+1][c]=true;
                qu.offer(new int[]{r+1,c,d+1});
            }
            if(c+1<mat[0].length && !visited[r][c+1]){
                visited[r][c+1]=true;
                qu.offer(new int[]{r,c+1,d+1});
            }
        }
    }
}