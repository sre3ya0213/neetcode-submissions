class Solution {

    private List<String> res;
    public void dfs(String node,Map<String, PriorityQueue<String>> adjMap) {
        while(adjMap.containsKey(node) && !adjMap.get(node).isEmpty()) {
            dfs(adjMap.get(node).poll(),adjMap);
        }
        res.add(node);
    }
    public List<String> findItinerary(List<List<String>> tickets) {
        Map<String, PriorityQueue<String>> adjMap = new HashMap<>();
        res = new ArrayList<>();
        for(List<String> ticket : tickets) {
            adjMap.computeIfAbsent(ticket.get(0), v -> new PriorityQueue<>((a,b) -> a.compareTo(b))).offer(ticket.get(1));
        }
        dfs("JFK",adjMap);
        Collections.reverse(res);
        return res;
    }
}
