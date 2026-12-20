class Solution {
    public int minimizeArrayValue(int[] nums) {
        long sum = 0;
        long ans = 0;
        long avg = 0;
        for(int i = 0; i < nums.length; i++){
            sum += nums[i];
            avg = (sum + i)/(i + 1);
            ans = Math.max(ans, avg);
        }
        return (int) ans;
    }
}