class Solution {
    public int removeAlmostEqualCharacters(String word) {
        int total = 0;
        for(int i = 0; i < word.length()-1; i++){
            int diff = Math.abs(word.charAt(i) - word.charAt(i+1));
            if(diff <= 1){
                total++;
                i++;
            }
        }
        return total;
    }
}