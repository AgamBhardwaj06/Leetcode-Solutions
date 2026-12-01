class Solution {
    public int lastStoneWeight(int[] stones) {
        PriorityQueue<Integer>qu=new PriorityQueue<>((a,b)->Integer.compare(b,a));
        for(int stone:stones){
            qu.offer(stone);
        }
        int y=0;
        int x=0;
        while(qu.size()>=2){
            y=qu.poll();
            x=qu.poll();
            if(x!=y){
                y=y-x;
                qu.offer(y);
            }
        }
        if(qu.size()==0) return 0;
        return qu.poll();
    }
}