class Solution {
    public int networkDelayTime(int[][] times, int n, int k) {

        List<List<int[]>> adjList = new ArrayList<>();
        int[] minTimes = new int[n+1];
        for(int i=0;i<=n;i++) {
            adjList.add(new ArrayList<>());
        }
        for(int i=0;i<times.length;i++) {
            adjList.get(times[i][0]).add(new int[]{times[i][1],times[i][2]});
        }
        PriorityQueue<int[]> minHeap = new PriorityQueue<>((a,b) -> Integer.compare(a[1],b[1]));
        for(int i=1;i<n+1;i++) {
            minTimes[i] = Integer.MAX_VALUE;
        }
        minHeap.offer(new int[]{k,0});
        while(!minHeap.isEmpty()) {
            int[] node = minHeap.poll();
            if(node[1] >= minTimes[node[0]]) {
                continue;
            }
            minTimes[node[0]] = node[1];
            for(int[] nei : adjList.get(node[0])) {
                if(node[1]+nei[1] >= minTimes[nei[0]]) {
                   continue;
                }
                minHeap.offer(new int[]{nei[0],node[1]+nei[1]});
            }
        }
        for(int time : minTimes) {
            if(time == Integer.MAX_VALUE) {
                return -1;
            }
        }
        return Arrays.stream(minTimes).max().getAsInt();
    }
}
