class Solution {
    public String sortVowels(String s) {
        int arr[] = new int[26];
        int firstOccurance[] = new int[26];
        Arrays.fill(firstOccurance, Integer.MAX_VALUE);
        for(int i = 0; i < s.length(); i++){
            char ch = s.charAt(i);
            if(ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u'){
                arr[ch - 'a']++;
                if(firstOccurance[ch - 'a'] == Integer.MAX_VALUE){
                    firstOccurance[ch - 'a'] = i;
                }
            }
        }
        StringBuilder vowels = new StringBuilder();
        for(int i = 0; i < 5; i++){
            int max = 0;
            int index = -1;
            int first = Integer.MAX_VALUE;
            for(int j = 0; j < 26; j++){
                if((arr[j] > max) || (arr[j] == max && arr[j] > 0 
                && firstOccurance[j] < first)){
                    max = arr[j];
                    index = j;
                    first = firstOccurance[j];
                }
            }
            if(index == -1){
                break;
            }
            arr[index] = 0;
            for(int k = 0; k < max; k++){
                vowels.append((char) ('a' + index));
            }
        }
        
        StringBuilder result = new StringBuilder();
        int curr = 0;
        for(int i = 0; i < s.length(); i++){
            char ch = s.charAt(i);
            if(ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u'){
                result.append(vowels.charAt(curr));
                curr++;
            }
            else{
                result.append(ch);
            }
        }
        return result.toString();
    }
}