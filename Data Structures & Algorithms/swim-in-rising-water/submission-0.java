class Solution {

    int[][] directions = new int[][]{{1,0},{0,1},{-1,0},{0,-1}};
    public int swimInWater(int[][] grid) {
        int n = grid.length;
        PriorityQueue<int[]> minHeap = new PriorityQueue<>((a,b)->Integer.compare(a[2],b[2]));
        minHeap.offer(new int[]{0,0,grid[0][0]});
        while(!minHeap.isEmpty()) {
            int[] pos = minHeap.poll();
            if(pos[0] == n-1 && pos[1] == n-1) {
                return pos[2];
            }
            grid[pos[0]][pos[1]] = -1;
            for(int[] dir : directions) {
                int r = pos[0]+dir[0],c = pos[1]+dir[1];
                if(r >= 0 && r < n && c >= 0 && c < n && grid[r][c] >= 0) {                
                    minHeap.offer(new int[]{r,c,Math.max(pos[2],grid[r][c])});
                }
            }
        }
        return -1;
    }
}
