class Solution {
    public boolean isBipartite(int[][] graph) {
        int m=graph.length;
        Queue<Integer>qu=new LinkedList<>();
        ArrayList<ArrayList<Integer>>adj=new ArrayList<>();
        for(int i=0;i<m;i++){
            ArrayList<Integer>temp=new ArrayList<>();
            for(int j=0;j<graph[i].length;j++){
                if(graph[i][j]>=0){
                    temp.add(graph[i][j]);
                }
            }
            adj.add(temp);
        }
        int s=adj.size();
        int[]color=new int[s];
        Arrays.fill(color,-1);
        for(int i=0;i<s;i++){
            if(color[i]==-1){
                if(check(adj,color,qu,i,s)==false)return false;
            }
        }
        return true;
    }
    public boolean check( ArrayList<ArrayList<Integer>>adj,int[]color,Queue<Integer>qu,int i,int edges){
        qu.offer(i);
        color[i]=0;
        while(!qu.isEmpty()){
           int idx=qu.poll();
           for(int node:adj.get(idx)){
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