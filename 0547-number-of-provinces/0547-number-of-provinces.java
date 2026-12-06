class Solution {
    public int findCircleNum(int[][] isConnected) {
        int count=0;
        boolean []visited=new boolean[isConnected.length];
        for(int i=0;i<isConnected.length;i++){
             if(!visited[i]){
                count++;
                dfs(visited,i,isConnected);
             }
        }
        return count;
    }
    public void dfs(boolean[]visited,int node,int [][]isConnected){
        for(int i=0;i<isConnected.length;i++){
            if(!visited[i] && isConnected[node][i]==1){
                visited[i]=true;
                dfs(visited,i,isConnected);
            }
        }
    }
}