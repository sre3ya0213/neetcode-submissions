class Solution {
    public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {
        int[] minCost = new int[n];
        int[] clone = new int[n];
        Arrays.fill(minCost, Integer.MAX_VALUE);
        Arrays.fill(clone, Integer.MAX_VALUE);
        minCost[src] = 0;
        clone[src] = 0;
        int i = k;
        while(i>=0) {
            for(int[] flight : flights) {
                if(clone[flight[0]] != Integer.MAX_VALUE) {
                    minCost[flight[1]] = Math.min(minCost[flight[1]],clone[flight[0]]+flight[2]);
                }
            }
            for(int j=0;j<n;j++) {
                clone[j] = minCost[j];
            }
            i--;
        }    
        return minCost[dst] != Integer.MAX_VALUE ? minCost[dst]  : -1;
    }
}
