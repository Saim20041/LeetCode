class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int idx = 0;
        int len = s.length();
        for(int i = 0; i < words.length; i++){
            String curr = words[i];
            if(idx == len){
                break;
            }
            if(len - idx < curr.length()){
                return false;
            }
            for(int j = 0; j < curr.length(); j++){
                if(s.charAt(idx) == curr.charAt(j)){
                    idx++;
                }
                else{
                    return false;
                }
                if(idx == len){
                    break;
                }
            }
        }
        if(idx == len){
            return true;
        }
        return false;
    }
}