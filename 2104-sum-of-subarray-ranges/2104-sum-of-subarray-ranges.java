class Solution {
    public long subArrayRanges(int[] nums) {
        long sum = 0;
        for(int i = 0; i < nums.length; i++){
            int greatest = nums[i];
            int smallest = nums[i];
            for(int j = i+1; j < nums.length; j++){
                greatest = Math.max(nums[j], greatest);
                smallest = Math.min(nums[j], smallest);
                sum+=(long) greatest-smallest;
            }
        }
        return sum;
    }
}