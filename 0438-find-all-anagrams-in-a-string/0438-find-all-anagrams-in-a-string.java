class Solution {
    public List<Integer> findAnagrams(String s, String p) {
        HashMap<Character, Integer> map = new HashMap<>();
        for (char ch : p.toCharArray()) {
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }
        List<Integer> result = new ArrayList<>();
        int remain = p.length();
        int left = 0;
        for (int right = 0; right < s.length(); right++) {
            char ch = s.charAt(right);
            if (map.containsKey(ch)) {
                if (map.get(ch) > 0) {
                    remain--;
                }
                map.put(ch, map.get(ch) - 1);
            }
            if (right - left + 1 > p.length()) {
                char curr = s.charAt(left);
                if (map.containsKey(curr)) {
                    map.put(curr, map.get(curr) + 1);
                    if (map.get(curr) > 0) {
                        remain++;
                    }
                    
                }
                left++;
            }
            if (remain == 0) {
                result.add(left);
            }

        }
        return result;
    }
}