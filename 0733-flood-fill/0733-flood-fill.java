class Pair{
    int row;
    int col;
    public Pair(int row,int col){
        this.row=row;
        this.col=col;
    }
}
class Solution {
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        int target=image[sr][sc];
        if(target==color) return image;
        image[sr][sc]=color;
        bfs(image,target,color,sr,sc);
        return image;
    }
    public void bfs(int [][]image,int target,int color,int sr,int sc){
        Queue<Pair>qu=new LinkedList<>();
        qu.offer(new Pair(sr,sc));
        while(!qu.isEmpty()){
            Pair p=qu.poll();
            if(p.row+1<image.length && image[p.row+1][p.col]==target){
                image[p.row+1][p.col]=color;
                qu.offer(new Pair(p.row+1,p.col));
            }
            if(p.row-1>=0 && image[p.row-1][p.col]==target){
                image[p.row-1][p.col]=color;
                qu.offer(new Pair(p.row-1,p.col));
            }
            if(p.col+1<image[0].length && image[p.row][p.col+1]==target){
                image[p.row][p.col+1]=color;
                qu.offer(new Pair(p.row,p.col+1));
            }
            if(p.col-1>=0 && image[p.row][p.col-1]==target){
                image[p.row][p.col-1]=color;
                qu.offer(new Pair(p.row,p.col-1));
            }
        }

    }
}