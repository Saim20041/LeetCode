class Solution {
    public int sumOfBeauties(int[] nums) {
        int n = nums.length;
        int prefix[] = new int[n];
        int suffix[] = new int[n];
        int max = nums[0];
        int min = nums[n-1];
        prefix[0] = max;
        suffix[n-1] = min;
        for(int i = 1; i < n-1; i++){
            if(nums[i] > max){
                max = nums[i];
            }
            if(nums[n-1-i] < min){
                min = nums[n-1-i];
            }
            prefix[i] = max;
            suffix[n-1-i] = min;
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