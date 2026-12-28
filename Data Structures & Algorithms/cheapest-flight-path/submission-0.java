class Solution {
    public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {

        List<List<int[]>> adjList = new ArrayList<>();
        boolean[][] visited = new boolean[n][k + 2];
        for(int i=0;i<n;i++) {
            adjList.add(new ArrayList<>());
        }
        for(int[] flight : flights) {
            adjList.get(flight[0]).add(new int[]{flight[1],flight[2]});
        }
        PriorityQueue<int[]> q = new PriorityQueue<>((a,b) -> Integer.compare(a[2],b[2]));
        q.offer(new int[]{src,0,0});
        while(!q.isEmpty()) {
            int[] node = q.poll();
            if(visited[node[0]][node[1]]) {
                continue;
            }
            visited[node[0]][node[1]] = true;
            if(node[0] == dst) {
                return node[2];
            }
            for(int[] nei :  adjList.get(node[0])) {
                if(node[1]+1 <= k+1) {
                    q.offer(new int[]{nei[0],node[1]+1,node[2]+nei[1]});
                }
            }
        }
        return -1;
    }
}
