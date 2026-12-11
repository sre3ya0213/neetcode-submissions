class Solution {
    public boolean validTree(int n, int[][] edges) {
        Set<Integer> visited = new HashSet<>();
        Queue<int[]> q = new LinkedList<>();
        List<List<Integer>> adjList = new ArrayList<>();
        for(int i=0;i<n;i++) {
            adjList.add(new ArrayList<>());
        }
        for(int[] arr : edges) {
            adjList.get(arr[0]).add(arr[1]);
            adjList.get(arr[1]).add(arr[0]);
        }
        q.offer(new int[]{0,-1});
        visited.add(0);
        while(!q.isEmpty()) {
            int[] cur = q.poll();
            for(int i : adjList.get(cur[0])) {
                if(i == cur[1]) {
                    continue;
                }
                if(visited.contains(i)) {
                    return false;
                }
                else {
                    q.offer(new int[]{i,cur[0]});
                    visited.add(i);
                }
            }
        }
        return visited.size() == n;
    }
}
