class Solution {
    public long maximumSumOfHeights(int[] heights) {
        long max = 0;
        for(int i = 0; i < heights.length; i++){
            int peak = heights[i];
            long curr = 0;
            for(int j = i+1; j < heights.length; j++){
                peak = Math.min(peak, heights[j]);
                curr+=peak;
            }
            peak = heights[i];
            for(int k = i; k >= 0; k--){
                peak = Math.min(peak, heights[k]);
                curr+=peak;
            }
            max = Math.max(curr, max);

        }
        return max;
    }
}