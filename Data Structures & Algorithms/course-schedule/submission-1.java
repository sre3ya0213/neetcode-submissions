class Solution {
    int[] state;
    boolean res;
    public void dfs(List<List<Integer>> adjList , int j) {
        if(state[j] == 2 || !res) {
            return;
        }
        if(state[j] == 1) {
            res = false;
            return;
        }
        state[j] = 1;
        for(int i=0;i<adjList.get(j).size();i++) {
            dfs(adjList,adjList.get(j).get(i));
        }
        state[j] = 2;
    }
    public boolean canFinish(int numCourses, int[][] prerequisites) {

        List<List<Integer>> adjList = new ArrayList<>();
        state = new int[numCourses];
        res = true;
        for(int i=0;i<numCourses;i++) {
            adjList.add(new ArrayList<>());
        }
        for(int[] arr : prerequisites) {
            adjList.get(arr[1]).add(arr[0]);
        }
        for(int i=0;i<numCourses;i++) {
            if(state[i] == 0) {
                dfs(adjList,i);
            }
        }
        return res;
    
    }
}
