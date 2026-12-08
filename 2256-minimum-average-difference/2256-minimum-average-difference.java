class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long prefix[] = new long[n];
        long sum = nums[0];
        prefix[0] = nums[0];
        for(int i = 1; i < n; i++){
            prefix[i] = prefix[i-1]+nums[i];
            sum+=nums[i];
        }
        long min = Integer.MAX_VALUE;
        int index = -1;
        for(int i = 0; i < prefix.length; i++){
            
            long left = prefix[i]/(i+1);
            long right = 0;
            if(i != n-1){
                right = (sum - prefix[i])/(n-i-1);
            }
            long curr = Math.abs(right - left);
            if(curr < min){
                min = curr;
                index = i;
            }
        }
        return index;

    }
}