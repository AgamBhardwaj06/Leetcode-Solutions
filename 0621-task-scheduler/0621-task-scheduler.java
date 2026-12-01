class Solution {
    public int leastInterval(char[] tasks, int n) {
        int []map=new int[26];
        for(int i=0;i<tasks.length;i++){
            map[tasks[i]-'A']++;
        }
        PriorityQueue<Integer>pq=new PriorityQueue<>((a,b)->(b-a));
        for(int i:map){
            if(i>0){
                pq.offer(i);
            }
        }
        int time=0;
        while(!pq.isEmpty()){
            ArrayList<Integer>temp=new ArrayList<>();
            for(int i=1;i<=n+1;i++){
                if(!pq.isEmpty()){
                    int freq=pq.poll();
                    freq--;
                    temp.add(freq);
                }
            }
            for(int f:temp){
                if(f>0){
                    pq.offer(f);
                }
            }
            if(pq.isEmpty()){
                time+=temp.size();
            }else{
                time+=n+1;
            }
        }
        return time;
    }
}