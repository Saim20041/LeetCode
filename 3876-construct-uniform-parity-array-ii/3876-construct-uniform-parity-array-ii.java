class Solution {
    public boolean uniformArray(int[] nums1) {
        int smallest = Integer.MAX_VALUE;

        for(int num : nums1){
            smallest = Math.min(num, smallest);
        }

        if(smallest % 2 == 1){
            return true;
        }

        for(int num : nums1){
            if(num % 2 == 1){
                return false;
            }
        }
        return true;
    }
}