class Solution {
    public int findUnsortedSubarray(int[] nums) {
        int[] sorted = nums.clone();
        java.util.Arrays.sort(sorted);
        int i = 0;
        int j = nums.length-1;
        while(i < j && nums[i] == sorted[i]) i++;
        while(i < j && nums[j] == sorted[j]) j--;

        if(i == j) return 0;
        return j-i+1;

    }
}