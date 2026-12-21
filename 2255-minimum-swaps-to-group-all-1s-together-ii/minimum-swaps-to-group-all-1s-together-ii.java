class Solution {
    public int minSwaps(int[] nums) {
        int n = nums.length;
        int one = 0;
        int zero = 0;
        for(int num : nums){
            if(num == 1) one++;
        }
        if(one <= 1) return 0;
        for(int i = 0; i < one; i++){
            if(nums[i] == 0) zero++;
        }
        int ans = zero;

        for(int i = one; i < n + one; i++){
            if(nums[(i - one)%n] == 0) zero--;
            if(nums[i % n] == 0) zero++;
            ans = Math.min(ans,zero);
        }
        return ans;
    }
}