class Solution {

    public boolean canFinish(int numCourses, int[][] prerequisites) {
        int[] indegree = new int[numCourses];
        List<List<Integer>> adjList = new ArrayList<>();
        Queue<Integer> q = new LinkedList<>();

        for(int i=0;i<numCourses;i++) {
            adjList.add(new ArrayList<>());
        }
        for(int[] arr : prerequisites) {
            adjList.get(arr[1]).add(arr[0]);
            indegree[arr[0]]++;
        }
        int finish = 0;
        for(int i=0;i<numCourses;i++) {
            if(indegree[i]==0) {
                q.offer(i);
                finish++;
            }
        }
        while(!q.isEmpty()) {
            int cur = q.poll();
            for(int crs : adjList.get(cur)) {
                indegree[crs]--;
                if(indegree[crs] == 0) {
                    q.offer(crs);
                    finish++;
                }
            }
        }
        return finish == numCourses;
        
    }
}
