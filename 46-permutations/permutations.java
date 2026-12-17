class Solution {
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> curr = new ArrayList<>();
        int[] used = new int[nums.length];
        solve(0,nums,curr,ans,used);
        return ans;
    }
    private void solve(int i, int[] nums, List<Integer> curr, List<List<Integer>> ans, int[] used){
        if(i == nums.length){
            ans.add(new ArrayList<>(curr));
            return;
        }
        for(int j = 0; j < nums.length; j++){
            if(used[j]==1) continue;
            used[j] = 1;
            curr.add(nums[j]);
            solve(i + 1,nums, curr, ans, used);
            curr.remove(curr.size()-1);
            used[j]=0;
        }
    }
}