class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> temp = new ArrayList<>();
        solve(0,candidates, target, ans, temp);
        return ans; 
    }
    private void solve(int i,int[] arr, int target, List<List<Integer>> ans, List<Integer> temp){
        if(target == 0){
            ans.add(new ArrayList<>(temp));
            return;
        }
        if(i == arr.length){
            return;
        }
        if(arr[i] <= target){
            temp.add(arr[i]);
            solve(i, arr,target - arr[i], ans, temp);
            temp.remove(temp.size()-1);
        }
            solve(i + 1, arr, target, ans, temp);
    }
}