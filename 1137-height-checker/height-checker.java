class Solution {
    public int heightChecker(int[] heights) {
        int n = heights.length;
        int[] dup = new int[n];
        for(int i = 0; i < n; i++){
            dup[i] = heights[i];
        }
        Arrays.sort(dup);
        int count = 0;
        for(int i = 0; i < n; i++){
            if(dup[i]!=heights[i]){
                count++;
            }
        }
        return count;
    }
}