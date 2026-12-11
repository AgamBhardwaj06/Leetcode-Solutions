// class Solution {
//     public void solve(char[][] board){
//         int m=board.length;
//         int n=board[0].length;
//         // char[][] res=new char[m][n];
//         boolean[][] visited=new boolean[m][n];
//         Queue<int[]>qu=new LinkedList<>();
//         for(int i=0;i<n;i++){
//             if(!visited[0][i] && board[0][i]=='O'){
//                 visited[0][i]=true;
//                 qu.offer(new int[]{0,i});
//             }
//             if(!visited[m-1][i] && board[m-1][i]=='O'){
//                 visited[m-1][i]=true;
//                 qu.offer(new int[]{m-1,i});
//             }
//         }
//         for(int i=0;i<m;i++){
//             if(!visited[i][0] && board[i][0]=='O'){
//                 visited[i][0]=true;
//                 qu.offer(new int[]{i,0});
//             }
//             if(!visited[i][n-1] && board[i][n-1]=='O'){
//                 visited[i][n-1]=true;
//                 qu.offer(new int[]{i,n-1});
//             }
//         }
//         bfs(board,visited,qu);
//         for(int i=0;i<m;i++){
//             for(int j=0;j<n;j++){
//                 if(!visited[i][j] && board[i][j]=='O'){
//                     board[i][j]='X';
//                 }
//             }
//         }
//     }
//     public void bfs(char[][]board,boolean[][]visited,Queue<int[]>qu){
//         while(!qu.isEmpty()){
//             int[]curr=qu.poll();
//             int row=curr[0];
//             int col=curr[1];
//             if(row-1>=0 && !visited[row-1][col] && board[row-1][col]=='O'){
//                 visited[row-1][col]=true;
//                 qu.offer(new int[]{row-1,col});
//             }
//             if(row+1<board.length && !visited[row+1][col] && board[row+1][col]=='O'){
//                 visited[row+1][col]=true;
//                 qu.offer(new int[]{row+1,col});
//             }
//             if(col-1>=0 && !visited[row][col-1] && board[row][col-1]=='O'){
//                 visited[row][col-1]=true;
//                 qu.offer(new int[]{row,col-1});
//             }
//             if(col+1<board[0].length && !visited[row][col+1] && board[row][col+1]=='O'){
//                 visited[row][col+1]=true;
//                 qu.offer(new int[]{row,col+1});
//             }
//         }
//     }
// }


class Solution {
    public void solve(char[][] board){
        int m=board.length;
        int n=board[0].length;
        boolean[][] visited=new boolean[m][n];
        for(int i=0;i<n;i++){
            if(!visited[0][i] && board[0][i]=='O'){
                visited[0][i]=true;
                dfs(board,visited,0,i);
            }
            if(!visited[m-1][i] && board[m-1][i]=='O'){
                visited[m-1][i]=true;
                dfs(board,visited,m-1,i);
            }
        }
        for(int i=0;i<m;i++){
            if(!visited[i][0] && board[i][0]=='O'){
                visited[i][0]=true;
               dfs(board,visited,i,0);
            }
            if(!visited[i][n-1] && board[i][n-1]=='O'){
                visited[i][n-1]=true;
                dfs(board,visited,i,n-1);
            }
        }
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(!visited[i][j] && board[i][j]=='O'){
                    board[i][j]='X';
                }
            }
        }
    }
    public void dfs(char[][]board,boolean[][]visited,int row,int col){
        for(int i=0;i<board.length;i++){
             if(row-1>=0 && !visited[row-1][col] && board[row-1][col]=='O'){
                visited[row-1][col]=true;
                dfs(board,visited,row-1,col);
            }
            if(row+1<board.length && !visited[row+1][col] && board[row+1][col]=='O'){
                visited[row+1][col]=true;
                dfs(board,visited,row+1,col);
            }
            if(col-1>=0 && !visited[row][col-1] && board[row][col-1]=='O'){
                visited[row][col-1]=true;
                dfs(board,visited,row,col-1);
            }
            if(col+1<board[0].length && !visited[row][col+1] && board[row][col+1]=='O'){
                visited[row][col+1]=true;
                dfs(board,visited,row,col+1);
            }
        }
    }
}