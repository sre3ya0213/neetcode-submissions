class Solution {
    int[][] directions = new int[][]{{-1,0},{1,0},{0,1},{0,-1}};
    public void dfs(int[][] heights,int row,int col,boolean[][] visited) {
        visited[row][col] = true;
        for(int[] dir : directions) {
            int r=row+dir[0],c=col+dir[1];
            if(r>=0 && c>=0 && r<heights.length && c<heights[0].length && !visited[r][c] && heights[row][col] <= heights[r][c]) {
                dfs(heights,r,c,visited);
            }
        }
    }
    public List<List<Integer>> pacificAtlantic(int[][] heights) {
        int m = heights.length , n = heights[0].length;
        boolean[][] pacificVisited = new boolean[m][n];
        boolean[][] atlanticVisited = new boolean[m][n];
        List<List<Integer>> res = new ArrayList<>();
       
        for(int i=0;i<m;i++) {
            for(int j=0;j<n;j++) {
                if((i==0 || j==0) && !pacificVisited[i][j]) {
                    dfs(heights,i,j,pacificVisited);
                }
                if((i==m-1 || j==n-1) && !atlanticVisited[i][j]) {
                    dfs(heights,i,j,atlanticVisited);
                }
            }
        }
        for(int i=0;i<m;i++) {
            for(int j=0;j<n;j++) {
                if(pacificVisited[i][j] && atlanticVisited[i][j]) {
                    res.add(new ArrayList<>(Arrays.asList(i,j)));
                }
            }
        }
        return res;
    }
}
