class Solution {
    public int longestCommonPrefix(int[] arr1, int[] arr2) {
        HashSet<Integer> set = new HashSet<>();
        for(int i = 0; i < arr1.length; i++){
            int curr = arr1[i];
            set.add(curr);
            while(curr > 0){
                curr/=10;
                set.add(curr);
            }
        }
        int max = 0;
        for(int i = 0; i < arr2.length; i++){
            int curr = arr2[i];
            while(curr > 0){
                if(set.contains(curr)){
                    int len = 0;
                    while(curr > 0){
                        curr/=10;
                        len++;
                    }
                    max = Math.max(max, len);
                }
                else{
                    curr/=10;
                }  
            } 


        }
        return max;
    }
}