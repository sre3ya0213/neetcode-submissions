class Solution {

    int[][] directions = new int[][]{{0,1},{1,0},{-1,0},{0,-1}};
    public void bfs(int[][] heights,boolean[][] visited, Queue<int[]> q) {
        while(!q.isEmpty()) {
            int[] node = q.poll();
            int row = node[0],col = node[1];
            visited[row][col] = true; 
            for(int[] dir : directions) {
                int r=row+dir[0],c=col+dir[1];
                if(r>=0 && c>=0 && r<heights.length && c<heights[0].length && !visited[r][c] && heights[row][col] <= heights[r][c]) {
                    q.offer(new int[]{r,c});
                }
            }
            
        }
    }
    public List<List<Integer>> pacificAtlantic(int[][] heights) {
        List<List<Integer>> res = new ArrayList<>();
        int m=heights.length,n=heights[0].length;
        boolean[][] pacific = new boolean[m][n];
        boolean[][] atlantic = new boolean[m][n];
        Queue<int[]> qP = new LinkedList<>();
        Queue<int[]> qA = new LinkedList<>();
        for(int i=0;i<m;i++) {
            qP.offer(new int[]{i,0});
            qA.offer(new int[]{i,n-1});
        }
        for(int j=0;j<n;j++) {
            qP.offer(new int[]{0,j});
            qA.offer(new int[]{m-1,j});
        }
        bfs(heights,pacific,qP);
        bfs(heights,atlantic,qA);
        for(int i=0;i<m;i++) {
            for(int j=0;j<n;j++) {
                if(pacific[i][j] && atlantic[i][j]) {
                    res.add(new ArrayList<>(Arrays.asList(i,j)));
                }
            }
        }
        return res;
        
    }
}
