class Solution {

    boolean[] visited;
    int finish;
    public boolean dfs(List<List<Integer>> adjList,int parent,int cur) {
        visited[cur] = true;
        finish++;
        for(int i : adjList.get(cur)) {
            if(!visited[i]) {
                if(!dfs(adjList,cur,i)) {
                    return false;
                }
            }
            else if(i != parent) {
                return false;
            }
        } 
        return true;
    }
    public boolean validTree(int n, int[][] edges) {
        visited = new boolean[n];
        finish = 0;
        List<List<Integer>> adjList = new ArrayList<>();
        for(int i=0;i<n;i++) {
            adjList.add(new ArrayList<>());
        }
        for(int[] arr : edges) {
            adjList.get(arr[0]).add(arr[1]);
            adjList.get(arr[1]).add(arr[0]);
        }
        return dfs(adjList,-1,0) && finish == n;
    }
}
