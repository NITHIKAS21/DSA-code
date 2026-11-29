class Solution {
    public List<Boolean> kidsWithCandies(int[] candies, int extraCandies) {
        int max = 0;
        for(int i = 0; i < candies.length; i++){
            max = Math.max(max,candies[i]);
        }

        List <Boolean> result = new ArrayList<>();

        for(int candy : candies){
            if(candy + extraCandies >= max){
                result.add(true);
            }
            else{
                result.add(false);
            }
        }
        return result;
    }
}