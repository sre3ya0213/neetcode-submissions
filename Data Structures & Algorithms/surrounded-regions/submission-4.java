class Solution {

    int[][] directions = new int[][]{{0,1},{1,0},{-1,0},{0,-1}};
    public void solve(char[][] board) {
       
        if(board.length==0 || board[0].length==0) {
            return;
        }
        int m = board.length , n=board[0].length;
        Queue<int[]> q = new LinkedList<>();
        for(int i=0;i<m;i++) {
            for(int j=0;j<n;j++) {
                if((i==0 || j==0 || i==m-1 || j==n-1) && board[i][j] == 'O') {
                    q.offer(new int[]{i,j});
                    board[i][j] = '#';
                }
            }
        }
       
        while(!q.isEmpty()) {
            int[] pos = q.poll();
            int row = pos[0] , col = pos[1];
                for(int[] dir : directions) {
                    int r = row + dir[0] , c = col + dir[1];
                    if(r >=0 && c >= 0 && r < m && c < n && board[r][c] == 'O') {
                        board[r][c] = '#';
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
