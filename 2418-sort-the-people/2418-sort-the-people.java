class Solution {
    public String[] sortPeople(String[] names, int[] heights) {
        Integer indices[] = new Integer[heights.length];
        for(int i = 0; i < heights.length; i++){
            indices[i]=i;
        }
        Arrays.sort(indices, (a,b) -> Integer.compare(heights[b], heights[a]));
        String result[] = new String[heights.length];
        for(int i = 0; i < heights.length; i++){
            result[i] = names[indices[i]];
        }
        return result;
    }
}