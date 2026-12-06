class Solution {
    public int[] simulateArray(int[] nums, int k) {
        int n = nums.length;
        int updated[] = Arrays.copyOf(nums, n);
        for(int i = 0; i < k; i++){
            for(int j = 0; j < n; j++){
                if(j > 0 && nums[j] > nums[j - 1]){
                    updated[j]++;
                }
                if(j < n - 1 && nums[j] <= nums[j + 1]){
                    updated[j]--;
                }
            }
            for(int j = 0; j < n; j++){
                nums[j] = updated[j];
            }
            
        }
        return nums;
    }
}