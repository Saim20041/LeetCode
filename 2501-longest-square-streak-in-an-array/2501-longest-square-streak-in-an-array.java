class Solution {
    public int longestSquareStreak(int[] nums) {
        HashSet<Long> set = new HashSet<>();
        for(int num: nums){
            set.add((long)num);
        }
        int max = -1;
        for(int i = 0; i < nums.length; i++){
            long curr = nums[i];
            int count = 1;
            while(set.contains(curr * curr)){
                long next = curr * curr;
                if(set.contains(next)){
                    count++;
                    curr = next;
                    max = Math.max(max, count);
                }
            }
        }
        return max;
    }
}