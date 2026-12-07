class Solution {
    public int countTestedDevices(int[] batteryPercentages) {
        int count = 0;
        int n = batteryPercentages.length;

        for(int i = 0; i < n; i++){
            if(batteryPercentages[i] - count > 0){
                count++;
            }
        }
        return count;
    }
}