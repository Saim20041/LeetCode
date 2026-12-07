class Solution {
    public int minimumBuckets(String hamsters) {
        int res = helper(0, hamsters, -2);
        return res >= 0? res : -1;
    }
    public int helper(int i, String hamsters, int lastBucket){
        if(i == hamsters.length()){
            return 0;
        }
        if(hamsters.charAt(i) == 'H' && lastBucket!=i-1){
            if(i < hamsters.length()-1 && hamsters.charAt(i+1) == '.'){
                return helper(i+1, hamsters, i+1) + 1;
            }
            else if(i > 0 && hamsters.charAt(i-1) == '.'){
                return helper(i+1, hamsters, i-1) + 1;
            }
            else{
                return Integer.MIN_VALUE;
            }
        }
        return helper(i+1, hamsters, lastBucket);
    }
}