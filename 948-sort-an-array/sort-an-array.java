class Solution {
    public int[] sortArray(int[] nums) {
        merge(nums, 0, nums.length - 1);
        return nums;
    }
    public void merge(int[] nums,int low,int high){
        if(low >= high){
            return;
        }
        int mid = low + (high-low)/2;

        merge(nums, low, mid);
        merge(nums, mid + 1, high);
        mergersort(nums,low,mid,high);
    }
    public void mergersort(int[] nums, int low, int mid, int high){
        int[] temp = new int[high-low+1];
        int i = low;
        int j = mid + 1;
        int k = 0;

        while(i <= mid && j <= high){
            if(nums[i] <= nums[j])
                temp[k++] = nums[i++];
            else
                temp[k++] = nums[j++];
        }
        while(i <= mid)
            temp[k++] = nums[i++];
        
        while(j <= high)
            temp[k++] = nums[j++];

        for(int a = 0; a < temp.length; a++){
            nums[low + a] = temp[a];
        }
    }
}