class Solution {

    List<Integer> res;
    int[] visited;
    int cur;
    public boolean dfs(List<List<Integer>> adjList , int i) {
        if(visited[i] == 1) {
            return false;
        }
        visited[i] = 1;
        for(int j=0;j<adjList.get(i).size();j++) {
            if(visited[adjList.get(i).get(j)] != 2) {
                if(!dfs(adjList,adjList.get(i).get(j))) return false;
            }
        }
        visited[i] = 2;
        res.add(i);
        return true;
    }
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        res = new ArrayList<>();
        visited = new int[numCourses];
        List<List<Integer>> adjList = new ArrayList<>();
    
        for(int i=0;i<numCourses;i++) {
            adjList.add(new ArrayList<>());
        }

        for(int[] arr : prerequisites) {
            adjList.get(arr[0]).add(arr[1]);
        }
        for(int i=0;i<numCourses;i++) {
            if(visited[i] == 0) {
                if(!dfs(adjList,i)) {
                    return new int[0];
                }
            }
        }
        return res.stream().mapToInt(Integer::intValue).toArray();
    }
}
