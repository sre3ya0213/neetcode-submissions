class Solution {

    int[][] directions = new int[][]{{0,1},{1,0},{-1,0},{0,-1}};
    public void solve(char[][] board) {
        int m = board.length , n=board[0].length;
        if(m==0 || n==0) {
            return;
        }
        Queue<int[]> q = new LinkedList<>();
        for(int i=0;i<m;i++) {
            if(board[i][0] == 'O') {
                q.offer(new int[]{i,0});
            }
            if(board[i][n-1] == 'O') {
                q.offer(new int[]{i,n-1});
            }
        }
        for(int j=0;j<n;j++) {
            if(board[0][j] == 'O') {
                q.offer(new int[]{0,j});
            }
            if(board[m-1][j] == 'O') {
                q.offer(new int[]{m-1,j});
            }
        }
        while(!q.isEmpty()) {
            int[] pos = q.poll();
            int row = pos[0] , col = pos[1];
            board[row][col] = '#';
            for(int[] dir : directions) {
                int r = row + dir[0] , c = col + dir[1];
                if(r >=0 && c >= 0 && r < m && c < n && board[r][c] == 'O') {
                    q.offer(new int[]{r,c});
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
