class Solution {
    public int minDeletion(String s, int k) {
        int alpha[] = new int[26];
        for(char ch : s.toCharArray()){
            alpha[ch - 'a']++;
        }
        int total = 0;
        for(int num : alpha){
            if(num > 0){
                total++;
            }
        }
        if(total <= k){
            return 0;
        }
        int deletes = 0;
        Arrays.sort(alpha);
        int neededToDelete = total - k;
        for(int i = 0; i < alpha.length; i++){
            if(alpha[i] == 0){
                continue;
            }
            else{
                deletes += alpha[i];
                neededToDelete--;
            }
            if(neededToDelete==0){
                return deletes;
            }
        }
        return deletes;
    }
}