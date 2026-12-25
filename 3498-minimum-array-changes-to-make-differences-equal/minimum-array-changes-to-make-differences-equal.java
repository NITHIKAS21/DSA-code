class Solution {
    public int minChanges(int[] nums, int k) {
        int n = nums.length;
        int ans = Integer.MAX_VALUE;
        int pairs = n/2;
        int[] diff = new int[k+2];
        for(int i = 0; i < pairs; i++){
            int a = nums[i];
            int b = nums[n-1-i];
            int high = Math.max(a,b);
            int low = Math.min(a,b);
            int maxDiff = Math.max(high, k - low);
            int cur = Math.abs(a-b);
            diff[0] += 1;
            diff[maxDiff + 1] += 1;

            diff[cur] -=1;
            diff[cur + 1] += 1; 
        }
        int changes = 0;
        for(int i = 0; i <= k; i++){
            changes += diff[i];
            ans = Math.min(ans, changes);
        }
        return ans;
    }
}