class Solution {
    public int networkDelayTime(int[][] times, int n, int k) {

        List<List<int[]>> adjList = new ArrayList<>();
        Set<Integer> visited = new HashSet<>();
        int time = 0;
        for(int i=0;i<=n;i++) {
            adjList.add(new ArrayList<>());
        }
        for(int i=0;i<times.length;i++) {
            adjList.get(times[i][0]).add(new int[]{times[i][1],times[i][2]});
        }
        PriorityQueue<int[]> minHeap = new PriorityQueue<>((a,b) -> Integer.compare(a[1],b[1]));
       
        minHeap.offer(new int[]{k,0});
        
        while(!minHeap.isEmpty()) {
            int[] node = minHeap.poll();
            if(visited.contains(node[0])) {
                continue;
            }
            time = node[1];
            visited.add(node[0]);
            for(int[] nei : adjList.get(node[0])) {
                if(visited.contains(nei[0])) {
                   continue;
                }
                minHeap.offer(new int[]{nei[0],node[1]+nei[1]});
            }
        }
    
        return visited.size() == n ? time : -1;
    }
}
