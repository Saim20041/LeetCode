class Solution {
    public int sumOfBeauties(int[] nums) {
        int n = nums.length;
        int prefix[] = new int[n];
        int suffix[] = new int[n];
        int min = nums[0];
        int max = nums[n-1];
        prefix[0] = min;
        suffix[n-1] = max;
        for(int i = 1; i < n-1; i++){
            if(nums[i] > min){
                min = nums[i];
            }
            if(nums[n-1-i] < max){
                max = nums[n-1-i];
            }
            prefix[i] = min;
            suffix[n-1-i] = max;
        }
        int ans = 0;
        for(int i = 1; i < n-1; i++){
            if(prefix[i-1] < nums[i] && nums[i] < suffix[i+1]){
                ans+=2;
            }
            else if(nums[i-1] < nums[i] && nums[i] < nums[i+1]){
                ans+=1;
            }
        }
        return ans;
    }
}