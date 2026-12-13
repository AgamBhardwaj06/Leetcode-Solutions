class Solution {
    public boolean isBipartite(int[][] graph) {
        int m=graph.length;
        Queue<Integer>qu=new LinkedList<>();
        // ArrayList<ArrayList<Integer>>adj=new ArrayList<>();
        // for(int i=0;i<m;i++){
        //     ArrayList<Integer>temp=new ArrayList<>();
        //     for(int j=0;j<graph[i].length;j++){
        //         if(graph[i][j]>=0){
        //             temp.add(graph[i][j]);
        //         }
        //     }
        //     adj.add(temp);
        // }
        // int s=adj.size();
        int[]color=new int[m];
        Arrays.fill(color,-1);
        for(int i=0;i<m;i++){
            if(color[i]==-1){
                if(check(graph,color,qu,i)==false)return false;
            }
        }
        return true;
    }
    public boolean check(int[][] graph,int[]color,Queue<Integer>qu,int i){
        qu.offer(i);
        color[i]=0;
        while(!qu.isEmpty()){
           int idx=qu.poll();
           for(int node:graph[idx]){
            if(color[node]==-1){
                color[node]=1-color[idx];
                qu.add(node);
            }
            else if(color[node]==color[idx])return false;
           }
        }
        return true;
    }
}