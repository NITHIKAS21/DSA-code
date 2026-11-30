class Solution {
    public boolean detectCapitalUse(String word) {
        int small = 0;
        int cap = 0;
        int length = word.length();

        char[] arr = word.toCharArray();

        for(int i = 0; i < length; i++){
            if(Character.isUpperCase(arr[i])){
                cap++;
            }
        }

        if(cap == length || cap == 0 || (Character.isUpperCase(arr[0]) && cap == 1)){
            return true;
        }

        return false;

    }
}