class Solution {
    public int[] findRedundantConnection(int[][] edges) {
        List<List<Integer>> adjList = new ArrayList<>();
        Queue<Integer> q = new LinkedList<>();
        int n = edges.length+1;
        int[] indegree = new int[n];
        for(int i=0;i<n;i++) {
            adjList.add(new ArrayList<>());
        }
        for(int[] arr : edges) {
            adjList.get(arr[0]).add(arr[1]);
            adjList.get(arr[1]).add(arr[0]);
            indegree[arr[0]]++;
            indegree[arr[1]]++;
        }
        for(int i=0;i<n;i++) {
            if(indegree[i] == 1) q.offer(i);
        }
        while(!q.isEmpty()) {
            int cur = q.poll();
            indegree[cur]--;
            for(int neigh : adjList.get(cur)) {
                indegree[neigh]--;
                if(indegree[neigh] == 1) {
                    q.offer(neigh);
                }
            }
        }
        for(int i=n-2;i>=0;i--) {
            if(indegree[edges[i][0]] == 2 && indegree[edges[i][1]] == 2) {
                return new int[]{edges[i][0],edges[i][1]};
            }
        }
        return new int[]{};
        
    }
}
