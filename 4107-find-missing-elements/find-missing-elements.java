class Solution {
    public List<Integer> findMissingElements(int[] nums) {
        List<Integer> ans = new ArrayList<>();
        int n = nums.length;
        Arrays.sort(nums);
        int start = nums[0];
        for(int i = 0; i < n; i++){
            if(start != nums[i]){
                ans.add(start);
                i--;
            }
            start++;
        }
        return ans;
    }
}