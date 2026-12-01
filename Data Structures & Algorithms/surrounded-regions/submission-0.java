class Solution {

    int[][] directions = new int[][]{{0,1},{1,0},{-1,0},{0,-1}};
    public void dfs(char[][] board,int r,int c) {
        if(r < 0 || c < 0 || r >= board.length || c >= board[0].length || board[r][c] == 'X' || board[r][c] == '#') {
            return;
        }
        board[r][c] = '#';
        for(int[] dir : directions) {
            int row = r + dir[0] , col = c + dir[1];
            dfs(board,row,col);
        }
    }
    public void solve(char[][] board) {
        int m = board.length,n=board[0].length;
        if(m == 0 || n==0) {
            return;
        }
        for(int i=0;i<m;i++) {
            for(int j=0;j<n;j++) {
                if((i==0 || j==0 || i==m-1 || j==n-1) && board[i][j] == 'O') {
                    dfs(board,i,j);
                }
            }
        }
        for(int i=0;i<m;i++) {
            for(int j=0;j<n;j++) {
                if(board[i][j] == '#') {
                    board[i][j] = 'O';
                }
                else if(board[i][j] == 'O') {
                    board[i][j] = 'X';
                }
            }
        }
    }
}
