class Solution {
    
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        List<List<Integer>> adjList = new ArrayList<>();
        int[] indegree = new int[numCourses];
        Queue<Integer> q = new LinkedList<>();
        for(int i=0;i<numCourses;i++) {
            adjList.add(new ArrayList<>());
        }
        for(int[] arr : prerequisites) {
            adjList.get(arr[1]).add(arr[0]);
            indegree[arr[0]]++;
        }
        for(int i=0;i<numCourses;i++) {
            if(indegree[i]==0) {
                q.offer(i);
            }
        }
        if(q.isEmpty()) {
            return false;
        }
        while(!q.isEmpty()) {
            int node = q.poll();
            for(int val : adjList.get(node)) {
                indegree[val]--;
                if(indegree[val] == 0) {
                    q.offer(val);
                }
            }
        }
        for(int i=0;i<numCourses;i++) {
            if(indegree[i] != 0) {
                return false;
            }
        }
        return true;
    }
}
