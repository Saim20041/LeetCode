class Solution {
    public int longestSquareStreak(int[] nums) {
        HashSet<Long> set = new HashSet<>();
        for(int num : nums){
            set.add((long)num);
        }
        int dp[] = new int[100000];
        Arrays.fill(dp, -1);
        int max = -1;
        for(int num : nums){
            int curr = helper(num, nums, dp, set);
            max = Math.max(curr, max);
        }
        return max > 0 ? max+1 : -1;
    }
    public int helper(int num, int nums[], int dp[], HashSet<Long> set){
        if(num >= 100000){
            return 0;
        }
        if(dp[num] != -1){
            return dp[num];
        }
        if(set.contains(1L*num*num)){
            dp[num] = 1+helper(num*num, nums, dp, set);
            return dp[num];
        }
        return 0;
    }
}