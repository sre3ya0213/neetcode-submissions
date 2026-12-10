class Solution {

    int[] indegree;
    List<Integer> res;
    public void dfs(List<List<Integer>> adjList,int i) {
        res.add(i);
        for(int j=0;j<adjList.get(i).size();j++) {
            int cur = adjList.get(i).get(j);
            indegree[cur]--;
            if(indegree[cur] == 0) {
                dfs(adjList,cur);
                indegree[cur] = -1;
            }
        }
    }
    public int[] findOrder(int numCourses, int[][] prerequisites) {

        indegree = new int[numCourses];
        res = new ArrayList<>();
        List<List<Integer>> adjList = new ArrayList<>();
        for(int i=0;i<numCourses;i++) {
            adjList.add(new ArrayList<>());
        }
        for(int[] arr : prerequisites) {
            indegree[arr[0]]++;
            adjList.get(arr[1]).add(arr[0]);
        }
        for(int i=0;i<numCourses;i++) {
            if(indegree[i] == 0) {
                dfs(adjList,i);
                indegree[i] = -1;
            }
        }
        return res.size() == numCourses ? res.stream().mapToInt(Integer::intValue).toArray() : new int[0];
    }
}
