class Solution {
    public int minimumChairs(String s) {
        int ans = 0;
        int per = 0;
        for(char c : s.toCharArray()){
            if(c == 'E'){
                per++;
                if(ans < per){
                    ans++;
                }
            }else{
                per--;
            }
        }
        return ans;
    }
}