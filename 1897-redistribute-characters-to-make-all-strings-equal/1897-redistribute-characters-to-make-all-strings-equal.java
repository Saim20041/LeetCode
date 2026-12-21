class Solution {
    public boolean makeEqual(String[] words) {
        int alpha[] = new int[26];
        for (String word : words) {
            for (char ch : word.toCharArray()) {
                alpha[ch - 'a']++;
            }
        }
        int n = words.length;

        for (int num : alpha) {
            if (num % n != 0) {
                return false;
            }
        }

        return true;
       
    }
}