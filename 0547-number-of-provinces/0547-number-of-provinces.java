class Solution {
    public int findCircleNum(int[][] isConnected) {
        int count=0;
        ArrayList<ArrayList<Integer>>adj=new ArrayList<>();
        for(int i=0;i<isConnected.length;i++){
            adj.add(new ArrayList<>());
        }
        for(int i=0;i<adj.size();i++){
            for(int j=0;j<adj.size();j++){
                if(isConnected[i][j]==1){
                    adj.get(i).add(j);
                    adj.get(j).add(i);
                }
            }
        }
        boolean []visited=new boolean[adj.size()];
        for(int i=0;i<adj.size();i++){
             if(!visited[i]){
                count++;
                dfs(visited,i,adj);
             }
        }
        return count;
    }
    public void dfs(boolean[]visited,int node,ArrayList<ArrayList<Integer>>adj){
        for(int i:adj.get(node)){
            if(!visited[i]){
                visited[i]=true;
                dfs(visited,i,adj);
            }
        }
    }
}