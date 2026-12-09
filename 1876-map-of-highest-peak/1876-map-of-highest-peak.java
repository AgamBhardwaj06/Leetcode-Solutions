class Solution {
    public int[][] highestPeak(int[][] isWater) {
        int m=isWater.length;
        int n=isWater[0].length;
        int res[][]=new int[m][n];
        boolean visited[][]=new boolean[m][n];
        Queue<int[]>qu=new LinkedList<>();
        for(int row=0;row<m;row++){
            for(int col=0;col<n;col++){
                if(isWater[row][col]==1){
                    visited[row][col]=true;
                    qu.offer(new int[]{row,col,0});
                }else{
                    res[row][col]=1;
                }
            }
        }
        bfs(isWater,visited,qu,res);
        return res;
    }
    public void bfs(int[][] isWater,boolean visited[][],Queue<int[]>qu,int[][]res){
        while(!qu.isEmpty()){
            int[]curr=qu.poll();
            int row=curr[0];
            int col=curr[1];
            int dist=curr[2];
            res[row][col]=dist;
            if(row-1>=0 && !visited[row-1][col]){
                visited[row-1][col]=true;
                qu.offer(new int[]{row-1,col,dist+1});
            }
            if(col-1>=0 && !visited[row][col-1]){
                visited[row][col-1]=true;
                qu.offer(new int[]{row,col-1,dist+1});
            }
            if(row+1<isWater.length && !visited[row+1][col]){
                visited[row+1][col]=true;
                qu.offer(new int[]{row+1,col,dist+1});
            }
            if(col+1<isWater[0].length && !visited[row][col+1]){
                visited[row][col+1]=true;
                qu.offer(new int[]{row,col+1,dist+1});
            }
        }
    }
}