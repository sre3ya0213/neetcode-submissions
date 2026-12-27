class Solution {
    public int minCostConnectPoints(int[][] points) {
        int n = points.length;
        int[] minCost = new int[n];
        boolean[] visited = new boolean[n];
        for(int i=1;i<n;i++) {
            minCost[i] = Integer.MAX_VALUE;
        }
        int cost = 0,i=0,edges=0;
        while(edges < n-1) {
            visited[i] = true;
            int next = -1;
            for(int j=0;j<n;j++) {
                if(!visited[j]) {
                    int cur = Math.abs(points[i][0]-points[j][0]) + Math.abs(points[i][1]-points[j][1]);
                    minCost[j] = Math.min(minCost[j],cur);
                    if(next == -1 || minCost[j] < minCost[next]) {
                        next = j;
                    }
                }
            }
            cost+=minCost[next];
            i=next; 
            edges++;
        }
        return cost;
    }
}
