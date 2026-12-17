class Solution {

    Set<Integer> visited;
    public boolean dfs(List<List<Integer>> adjList ,int parent,int node) {
        if(visited.contains(node)) return false;
        visited.add(node);
        for(int neigh : adjList.get(node)) {
            if(parent == neigh) continue;
            if(!dfs(adjList,node,neigh)) {
                return false;
            }
        }
        return true;
    }
    public boolean validTree(int n, int[][] edges) {
        List<List<Integer>> adjList = new ArrayList<>();
        visited = new HashSet<>();
        for(int i=0;i<n;i++) {
            adjList.add(new ArrayList<>());
        }
        for(int[] arr : edges) {
            adjList.get(arr[0]).add(arr[1]);
            adjList.get(arr[1]).add(arr[0]);
        }
        return dfs(adjList,-1,0) && visited.size() == n;

    }
}
