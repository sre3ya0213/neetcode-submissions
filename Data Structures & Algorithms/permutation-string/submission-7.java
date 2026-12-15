class Solution {

    public boolean checkInclusion(String s1, String s2) {

        if(s1.length() > s2.length()) {
            return false;
        }

        int[] arr1 = new int[26];
        int[] arr2 = new int[26];
        int matches = 0;

        for(int i=0;i<s1.length();i++) {
            arr1[s1.charAt(i)-'a']++;
            arr2[s2.charAt(i)-'a']++;
        }

        for(int i=0;i<26;i++) {
            if(arr1[i] == arr2[i]) {
                matches++;
            }
        }
        int l=0;
        for(int r=s1.length();r<s2.length();r++) {
            if(matches == 26) {
                return true;
            }
            int left = s2.charAt(l)-'a';
            int right = s2.charAt(r)-'a';
            if(arr1[left] == arr2[left]) {
                matches--;
            }
            else if(arr1[left] == arr2[left]-1) {
                matches++;
            }
            l++;
            arr2[left]--;
            if(arr1[right] == arr2[right]) {
                matches--;
            }
            else if(arr1[right] == arr2[right]+1) {
                matches++;
            }
            arr2[right]++;
        }
        return matches==26;

    }
}
