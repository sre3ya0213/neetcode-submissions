class Solution {
    public String foreignDictionary(String[] words) {
        Map<Character,Set<Character>> adjMap = new HashMap<>();
        StringBuilder res = new StringBuilder();
        int[] indegree = new int[26];
        for(String word : words) {
            for(char c : word.toCharArray()) {
                adjMap.putIfAbsent(c, new HashSet<>());
            }   
        }
        for(int i=0;i<words.length-1;i++) {
            int l1 = words[i].length();
            int l2 = words[i+1].length();
            int l = Math.min(l1,l2);
            boolean flag = false;
            for(int j=0;j<l;j++) {
                char c1 = words[i].charAt(j),c2 = words[i+1].charAt(j);
                if(c1 != c2) {
                    if (adjMap.get(c1).add(c2)) indegree[c2-'a']++;
                    flag = true;
                    break;
                }
            }
            if(l1>l2 && !flag) {
                return "";
            }
        }
        Queue<Character> q = new LinkedList<>();
        for(int i=0;i<26;i++) {
            char c = (char)('a'+i);
            if(indegree[i] == 0 && adjMap.containsKey(c)) {
                q.offer(c);
                res.append(c);
            }
        }
        while(!q.isEmpty()) {
            char c = q.poll();
            System.out.println(c);
            for(char nei : adjMap.get(c)) {
                indegree[nei - 'a']--;
                if(indegree[nei - 'a'] == 0) {
                    q.offer(nei);
                    res.append(nei);
                }
            }
        }
        if(res.length() != adjMap.size()) {
            return "";
        }
        return res.toString();
    }
}
