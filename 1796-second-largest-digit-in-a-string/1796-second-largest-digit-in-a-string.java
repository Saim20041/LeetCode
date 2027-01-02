class Solution {
    public int secondHighest(String s) {
        int nums[] = new int[10];
        for(char ch : s.toCharArray()){
            if(ch >= '0' && ch <= '9'){
                nums[ch - '0']++;
            }
        }
        int secLargest = 2;
        int res = -1;
        for(int i = 9; i >=0; i--){
            if(nums[i] > 0){
                if(secLargest == 1){
                    return i;
                }
                else{
                    secLargest--;
                }
            }
        }
        return res;
    }
}