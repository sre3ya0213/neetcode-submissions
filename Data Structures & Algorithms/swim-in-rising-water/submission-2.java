class Solution {

    int[][] directions = new int[][]{{1,0},{0,1}};
    public int find(int u,int[] parent) {
        if(u == parent[u]) {
            return u;
        }
        int root = find(parent[u],parent);
        parent[u] = root;
        return root;
    }
    public void union(int u,int v, int[] parent, int[] rank) {
        int pU = find(u,parent),pV = find(v,parent);
        if(pU == pV) {
            return;
        }
        if(rank[pU] < rank[pV]) {
            parent[pU] = pV;
        }
        else if(rank[pU] > rank[pV]) {
            parent[pV] = pU;
        }
        else {
            parent[pV] = pU;
            rank[pU]++;
        }
    }
    public boolean connected(int u,int v,int[] parent) {
        int pU = find(u,parent),pV = find(v,parent);
        if(pU == pV) {
            return true;
        }
        return false;
    }
    public int swimInWater(int[][] grid) {
        int n = grid.length;
        if(n==1) {
            return grid[0][0];
        }
        int[] parent = new int[n*n];
        int[] rank = new int[n*n];
        List<int[]> edges = new ArrayList<>();
        for(int i=0;i<n;i++) {
            for(int j=0;j<n;j++) {
                for(int[] dir : directions) {
                    int r=i+dir[0],c=j+dir[1];
                    if(r>=0 && c>=0 && r<n && c<n) {
                        edges.add(new int[]{i*n+j,r*n+c,Math.max(grid[i][j],grid[r][c])});
                    }
                }
            }
        }
        Collections.sort(edges,(a,b)->Integer.compare(a[2],b[2]));
        for(int i=0;i<n*n;i++) {
            parent[i] = i;
        }
        for(int[] edge : edges) {
            union(edge[0],edge[1],parent,rank);
            if(connected(0,n*n-1,parent)) {
                return edge[2];
            }
        }
        return -1;
    }
}
