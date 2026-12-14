class Solution {
    public int leastBricks(List<List<Integer>> wall) {

        int rows = wall.size();
        int max = 0;

        HashMap<Long, Integer> map = new HashMap<>();

        for(List<Integer> row : wall) {

            long sum = 0;

            for(int i = 0; i < row.size()-1; i++) {

                sum += row.get(i);

                int freq = map.getOrDefault(sum, 0) + 1;

                map.put(sum, freq);

                max = Math.max(max, freq);
            }
        }

        return rows - max;
    }
}