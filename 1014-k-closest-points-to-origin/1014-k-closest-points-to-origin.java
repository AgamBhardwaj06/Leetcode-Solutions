class Solution {
    public int[][] kClosest(int[][] points, int k) {
        int [][]res=new int[k][2];
        PriorityQueue<int []>qu=new PriorityQueue<>((a,b)->Integer.compare(b[0]*b[0]+b[1]*b[1],a[0]*a[0]+a[1]*a[1]));
        for(int []p:points){
            qu.offer(p);
            if(qu.size()>k){
                qu.poll();
            }
        }
        for(int i=0;i<k;i++){
            res[i]=qu.poll();   
        }
        return res;
    }
}