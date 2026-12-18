class Solution {
    private int[] res;
    private int[] rank;
    public int findParent(int node,int[] parent) {
        int cur = node;
        while(parent[node] != node) {
            node = parent[node];
        }
        parent[cur] = node;
        return node;
    }
    public boolean union(int u,int v,int[] parent) {
        int prntU = findParent(u,parent);
        int prntV = findParent(v,parent);
        if(prntU == prntV) {
            res[0] = u;
            res[1] = v;
            return false;
        }
        if(rank[prntU] == rank[prntV]) {
            parent[prntV] = prntU;
            rank[prntU]++;
        }
        else if(rank[prntU] > rank[prntV]) {
            parent[prntV] = prntU;
        }
        else {
            parent[prntU] = prntV;
        }
        return true;
    }
    public int[] findRedundantConnection(int[][] edges) {
        int n = edges.length+1;
        int[] parent = new int[n];
        rank = new int[n];
        res = new int[2];
        for(int i=0;i<n;i++) {
            parent[i] = i;
        }
        for(int[] arr : edges) {
            if(!union(arr[0],arr[1],parent)) {
                return res;
            }
        }
        return res;
    }
}
