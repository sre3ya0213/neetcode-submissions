class Solution {
    public int ladderLength(String beginWord, String endWord, List<String> wordList) {
        if(!wordList.contains(endWord)) {
            return 0;
        }
        Map<String,List<String>> mp = new HashMap<>();
        Set<String> visited = new HashSet<>();
        Queue<String> q = new LinkedList<>();
        wordList.add(beginWord);
        int res = 0;
        for(String word : wordList) {
            StringBuilder sb = new StringBuilder(word);
            for(int i=0;i<word.length();i++) {
                sb.setCharAt(i,'#');
                mp.computeIfAbsent(sb.toString(),v->new ArrayList<>()).add(word);
                sb.setCharAt(i,word.charAt(i));
            }
        }
        q.offer(beginWord);
        visited.add(beginWord);
        while(!q.isEmpty()) {
            res++;
            int size = q.size();
            for(int i=0;i<size;i++) {
                String cur = q.poll();
                StringBuilder sb = new StringBuilder(cur);
                for(int j=0;j<cur.length();j++) { 
                    sb.setCharAt(j,'#');
                    for(String word : mp.getOrDefault(sb.toString(),new ArrayList<>())) {
                        if(!visited.contains(word)) {
                            if(word.equals(endWord)) {
                                return res+1;
                            }
                            q.offer(word);
                            visited.add(word);
                        }
                    }
                    sb.setCharAt(j,cur.charAt(j));
                }
            }
        }
        return 0;
    }
}
