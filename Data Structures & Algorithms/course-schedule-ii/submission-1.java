class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        int[] indegree = new int[numCourses];
        int[] res = new int[numCourses];
        List<List<Integer>> adjList = new ArrayList<>();
        for(int i=0;i<numCourses;i++) {
            adjList.add(new ArrayList<>());
        }
        for(int[] arr : prerequisites) {
            indegree[arr[0]]++;
        }
        for(int[] arr : prerequisites) {
            adjList.get(arr[1]).add(arr[0]);
        }
        Queue<Integer> q = new LinkedList<>();
        int finish = numCourses;
        int j = 0;
        for(int i=0;i<numCourses;i++) {
            if(indegree[i] == 0) {
                q.offer(i);
                res[j] = i;
                j++;
                finish--;
            }
        }
        while(!q.isEmpty()) {
            int course = q.poll();
            for(int i=0;i<adjList.get(course).size();i++){
                int cur = adjList.get(course).get(i);
                indegree[cur]--;
                if(indegree[cur] == 0) {
                    q.offer(cur);
                    res[j] = cur;
                    j++;
                    finish--;
                }
            }
        }
        return finish == 0 ? res : new int[0];
        
    }
}
