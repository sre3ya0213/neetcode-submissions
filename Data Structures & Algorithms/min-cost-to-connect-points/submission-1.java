class Solution {

    public int find(int u,int[] parent) {
        if(u == parent[u]) {
            return parent[u];
        }
        int root = find(parent[u],parent);
        parent[u] = root;
        return root;
    }
    public boolean include(int u, int v, int[] parent, int[] rank) {
        int pU = find(u,parent);
        int pV = find(v,parent);
        if(pU == pV) {
            return false;
        }
        if(rank[pU] < rank[pV]) {
            parent[pU] = pV;
        }
        else if(rank[pU] > rank[pV]){
            parent[pV] = pU;
        }
        else {
            parent[pV] = pU;
            rank[pU]++;
        }
        return true;
    }

    public int minCostConnectPoints(int[][] points) {
        PriorityQueue<int[]> minHeap = new PriorityQueue<>((a,b)->Integer.compare(a[2],b[2]));
        int n = points.length;
        for(int i=0;i<n-1;i++) {
            for(int j=i+1;j<n;j++) {
                int cur = Math.abs(points[i][0]-points[j][0]) + Math.abs(points[i][1]-points[j][1]);
                minHeap.offer(new int[]{i,j,cur});
            }
        }
        int[] parent = new int[n];
        int[] rank = new int[n];
        for(int i=0;i<n;i++) {
            parent[i] = i;
        }
        int edges = 0,cost=0;
        while(!minHeap.isEmpty() && edges < n-1) {
            int[] cur = minHeap.poll();
            if(include(cur[0],cur[1],parent,rank)) {
                cost+=cur[2];
                edges++;
            }
        }
        return cost;
    }
}
