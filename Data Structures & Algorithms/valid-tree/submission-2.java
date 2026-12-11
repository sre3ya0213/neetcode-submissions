class Solution {

    Set<Integer> visited;
    public boolean dfs(List<List<Integer>> adjList,int parent,int cur) {
        if(visited.contains(cur)) return false;
        visited.add(cur);
        for(int i : adjList.get(cur)) {
            if(i == parent) {
                continue;
            }
            if(!dfs(adjList,cur,i)) {
                return false;
            } 
        } 
        return true;
    }
    public boolean validTree(int n, int[][] edges) {
        visited = new HashSet<>();
        List<List<Integer>> adjList = new ArrayList<>();
        for(int i=0;i<n;i++) {
            adjList.add(new ArrayList<>());
        }
        for(int[] arr : edges) {
            adjList.get(arr[0]).add(arr[1]);
            adjList.get(arr[1]).add(arr[0]);
        }
        if(!dfs(adjList,-1,0)) {
            return false;
        }
        return visited.size() == n;
    }
}
