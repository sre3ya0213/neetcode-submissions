class Solution {

    Set<Integer> visited;
    Set<Integer> cycle;
    List<Integer> res;
    public boolean dfs(List<List<Integer>> adjList,int node) {
        if(cycle.contains(node)) return false;
        if(visited.contains(node)) return true;
        cycle.add(node);
        for(int crs : adjList.get(node)) {
            if(!dfs(adjList,crs)) {
                return false;
            }
        }
        visited.add(node);
        cycle.remove(node);
        res.add(node);
        return true;
    }
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        List<List<Integer>> adjList = new ArrayList<>();
        visited = new HashSet<>();
        cycle = new HashSet<>();
        res = new ArrayList<>();
        for(int i=0;i<numCourses;i++) {
            adjList.add(new ArrayList<>());
        }
        for(int[] arr : prerequisites) {
            adjList.get(arr[0]).add(arr[1]);
        }
        for(int i=0;i<numCourses;i++) {
            if(!visited.contains(i)) {
                if(!dfs(adjList,i)) {
                    return new int[]{};
                }
            }
        }
        return res.stream().mapToInt(Integer::intValue).toArray();
    }
}
