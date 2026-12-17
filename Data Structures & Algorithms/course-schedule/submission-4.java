class Solution {

    Set<Integer> visiting;
    public boolean dfs(List<List<Integer>> adjList, int node) {
        if(visiting.contains(node)) return false;
        if(adjList.get(node).isEmpty()) return true;
        visiting.add(node);
        for(int course : adjList.get(node)) {
            if(!dfs(adjList,course)) return false;
        }
        visiting.remove(node);
        adjList.set(node,new ArrayList<>());
        return true;
    }
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        List<List<Integer>> adjList = new ArrayList<>();
        visiting = new HashSet<>();
        for(int i=0;i<numCourses;i++) {
            adjList.add(new ArrayList<>());
        }
        for(int[] arr : prerequisites) {
            adjList.get(arr[1]).add(arr[0]);
        }
        for(int i=0;i<numCourses;i++) {
            if(!visiting.contains(i)) {
                if(!dfs(adjList,i)) {
                    return false;
                }
            }
        }
        return true;
    }
}
