class Solution {

    Set<Integer> visited;
    public void dfs(List<List<Integer>> adjList,int node) {
        visited.add(node);
        for(int neigh : adjList.get(node)) {
            if(!visited.contains(neigh)) {
                dfs(adjList,neigh);
            }  
        }
    }
    public int countComponents(int n, int[][] edges) {
        visited = new HashSet<>();
        int res = 0;
        List<List<Integer>> adjList = new ArrayList<>();
        for(int i=0;i<n;i++) {
            adjList.add(new ArrayList<>());
        }
        for(int[] arr : edges) {
            adjList.get(arr[0]).add(arr[1]);
            adjList.get(arr[1]).add(arr[0]);
        }
        for(int i=0;i<n;i++) {
            if(!visited.contains(i)) {
                dfs(adjList,i);
                res++;
            }
        }
        return res;
        

    }
}
