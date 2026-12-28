class Solution {
    public int countConsistentStrings(String allowed, String[] words) {
        int ans = words.length;
        int [] freq = new int[26];
        for(char c : allowed.toCharArray()){
            freq[c-'a']++;
        }
        for(String w : words){
            for(char c : w.toCharArray()){
                if(freq[ c -'a'] <= 0){
                    ans--;
                    break;
                }
            }
        }
        return ans;
    }
}