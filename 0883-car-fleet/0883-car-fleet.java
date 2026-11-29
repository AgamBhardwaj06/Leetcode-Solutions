class Solution {
    public int carFleet(int target, int[] position, int[] speed) {
        int [][]pair=new int[position.length][2];
        for(int i=0;i<position.length;i++){
            pair[i][0]=position[i];
            pair[i][1]=speed[i];
        }
        Arrays.sort(pair,(a,b)->b[0]-a[0]);
        int fleet=0;
        double prevtime=0;
        for(int i=0;i<pair.length;i++){
            double currtime=(double)(target-pair[i][0])/pair[i][1];
            if(prevtime<currtime){
                fleet++;
                prevtime=currtime;
            }
        }
        return fleet;
    }
}