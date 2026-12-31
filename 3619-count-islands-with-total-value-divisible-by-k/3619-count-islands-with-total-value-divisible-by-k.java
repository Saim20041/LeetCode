class Solution {
    public int countIslands(int[][] grid, int k) {
        int total = 0;
        for(int i = 0; i < grid.length; i++){
            for(int j = 0; j < grid[0].length; j++){
                if(grid[i][j] > 0){
                    long res = helper(i, j, grid);
                    if(res % k == 0){
                        total++;
                    }
                }
            }
        }
        return total;

    }
    private long helper(int i, int j, int grid[][]){
        if(i < 0 || j < 0 || i >= grid.length || j >= grid[0].length || grid[i][j] == 0){
            return 0;
        }
        long sum = grid[i][j];
        grid[i][j] = 0;
        long case1 = helper(i+1, j, grid);
        long case2 = helper(i, j+1, grid);
        long case3 = helper(i-1, j, grid);
        long case4 = helper(i, j-1, grid);
        return sum + case1 + case2 + case3 + case4;
    }
}