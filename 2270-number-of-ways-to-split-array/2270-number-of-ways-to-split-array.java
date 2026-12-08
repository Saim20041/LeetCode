class Solution {
    public int waysToSplitArray(int[] nums) {
        long sum = 0;
        for(int num : nums){
            sum+=num;
        }
        long curr = 0;
        int valid = 0;
        for(int i = 0; i < nums.length-1; i++){
            curr+=nums[i];
            if(curr >= sum-curr){
                valid++;
            }
        }
        return valid;
    }
}