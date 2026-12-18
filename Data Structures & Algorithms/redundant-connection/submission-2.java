class Solution {
    private int[] res;
    private int[] rank;
    public int findParent(int node,int[] parent) {
        if(parent[node] == node) {
            return node;
        }
        int root = findParent(parent[node],parent);
        parent[node] = root;
        return root;
    }
    public boolean union(int u,int v,int[] parent) {
        int prntU = findParent(u,parent);
        int prntV = findParent(v,parent);
        if(prntU == prntV) {
            res[0] = u;
            res[1] = v;
            return false;
        }
        if(rank[u] == rank[v]) {
            parent[prntV] = prntU;
            rank[u]++;
        }
        else if(rank[u] > rank[v]) {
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
