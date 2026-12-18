class Solution {

    public boolean bfs(List<List<Integer>> adjList ,int u,int v) {
        Queue<int[]> q = new LinkedList<>();
        q.offer(new int[]{-1,u});
        while(!q.isEmpty()) {
            int[] cur = q.poll();
            for(int node : adjList.get(cur[1])) {
                if(node == v) {
                    return false;
                }
                if(cur[0] == node){
                    continue;
                }
                q.offer(new int[]{cur[1],node});
            }
        }
        return true;
     }
    public int[] findRedundantConnection(int[][] edges) {
        List<List<Integer>> adjList = new ArrayList<>();
        int n = edges.length+1;
        for(int i=0;i<n;i++) {
            adjList.add(new ArrayList<>());
        }
        for(int[] arr : edges) {
            if(!bfs(adjList,arr[0],arr[1])) {
                return arr;
            }
            adjList.get(arr[0]).add(arr[1]);
            adjList.get(arr[1]).add(arr[0]);
        }
        return new int[]{}; 
    }
}
