class Solution {
    public boolean isBipartite(int[][] graph) {
        int m=graph.length;
        int[]color=new int[m];
        Arrays.fill(color,-1);
        for(int i=0;i<m;i++){
            if(color[i]==-1){
                if(dfs(graph,color,i,0)==false)return false;
            }
        }
        return true;
    }
    // public boolean bfs(int[][] graph,int[]color,Queue<Integer>qu,int i){
    //     qu.offer(i);
    //     color[i]=0;
    //     while(!qu.isEmpty()){
    //        int idx=qu.poll();
    //        for(int node:graph[idx]){
    //         if(color[node]==-1){
    //             color[node]=1-color[idx];
    //             qu.add(node);
    //         }
    //         else if(color[node]==color[idx])return false;
    //        }
    //     }
    //     return true;
    // }

    public boolean dfs(int[][] graph,int[]color,int i,int c){
        color[i]=c;
        for(int node:graph[i]){
            if(color[node]==-1){
                if(dfs(graph,color,node,1-c)==false)return false;
            }
            else if(color[node]==c)return false;
        }
        return true;
    }
}