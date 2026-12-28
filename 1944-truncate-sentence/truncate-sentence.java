class Solution {
    public String truncateSentence(String s, int k) {
       StringBuilder result = new StringBuilder();
       for(String w : s.split("\\s+")){
            if(k == 0) break;
            if(result.length() > 0) result.append(' ');
            result.append(w);
            k--;
       } 
       return result.toString();
    }
}