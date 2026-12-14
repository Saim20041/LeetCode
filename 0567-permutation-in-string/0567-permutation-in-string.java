class Solution {
    public boolean checkInclusion(String s1, String s2) {
        if(s1.length() > s2.length()){
            return false;
        }
        int remainToMatch = s1.length();
        HashMap<Character, Integer> map = new HashMap<>();
        for(char ch : s1.toCharArray()){
            map.put(ch, map.getOrDefault(ch,0)+1);
        }
        int left = 0;
        for(int right = 0; right < s2.length(); right++){
            
            char ch = s2.charAt(right);
            if(map.containsKey(ch)){
                if(map.get(ch) > 0){
                    remainToMatch--;
                }
                map.put(ch, map.get(ch)-1);
            }
            if(right-left+1 > s1.length()){
                char curr = s2.charAt(left);
                if(map.containsKey(curr)){
                    if(map.get(curr) > -1){
                        remainToMatch++;
                    }
                    map.put(curr, map.get(curr)+1);
                }
                left++;
            }
            if(remainToMatch == 0){
                return true;
            }
        }
        return false;

    }
}