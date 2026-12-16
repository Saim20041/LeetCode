class Solution {
    HashSet<Long> set = new HashSet<>();
    HashMap<Long, Integer> dp = new HashMap<>();

    public int longestSquareStreak(int[] nums) {
        for(int num : nums){
            set.add((long)num);
        }

        int max = 0;

        for(int num : nums){
            max = Math.max(max, helper(num));
        }

        return max >= 2 ? max : -1;
    }

    public int helper(long num){
        if(dp.containsKey(num)){
            return dp.get(num);
        }

        long next = num * num;

        if(!set.contains(next)){
            dp.put(num, 1);
            return 1;
        }

        int ans = 1 + helper(next);
        dp.put(num, ans);

        return ans;
    }
}