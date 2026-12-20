class Solution {
    public int ladderLength(String beginWord, String endWord, List<String> wordList) {
        Set<String> toVisit = new HashSet<>();
        for(String str : wordList) {
            toVisit.add(str);
        }
        if(!toVisit.contains(endWord)) {
            return 0;
        }
        int res=1;
        Queue<String> q = new LinkedList<>();
        q.add(beginWord);
        while(!q.isEmpty()) {
            int size = q.size();
            for(int k=0;k<size;k++) {
                StringBuilder cur = new StringBuilder(q.poll());
                for(int i=0;i<cur.length();i++) {
                    char c = cur.charAt(i);
                    for(int j=0;j<26;j++) {
                        if(c-'a' == j) {
                            continue;
                        }
                        cur.setCharAt(i,(char)('a'+j));
                        String str = cur.toString();
                        if(toVisit.contains(str)) {
                            if(endWord.equals(str)){
                                return res+1;
                            }
                            q.add(str);
                            toVisit.remove(str);
                        }
                    }
                    cur.setCharAt(i,c);
                }
            }
            res++;
        }
        return 0;
    }
}
