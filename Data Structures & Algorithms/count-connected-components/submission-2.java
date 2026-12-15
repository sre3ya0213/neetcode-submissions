class Solution {

    public int countComponents(int n, int[][] edges) {

        Set<Integer> visited = new HashSet<>();
        List<List<Integer>> adjList = new ArrayList<>();
        for(int i=0;i<n;i++) {
            adjList.add(new ArrayList<>());
        }
        for(int[] arr : edges) {
            adjList.get(arr[0]).add(arr[1]);
            adjList.get(arr[1]).add(arr[0]);
        }
        Queue<Integer> q = new LinkedList<>();
        int res=0;
        for(int i=0;i<n;i++) {
            if(!visited.contains(i)) {
                visited.add(i);
                q.offer(i);
                while(!q.isEmpty()) {
                    int cur = q.poll();
                    for(int neigh : adjList.get(cur)) {
                        if(!visited.contains(neigh)) {
                            visited.add(neigh);
                            q.offer(neigh);
                        }
                    }
                }
                res++;
            }
        }
        return res;
    }
}
