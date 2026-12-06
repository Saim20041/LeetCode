class Solution {
    public int minFlips(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        int flipsC = 0;
        int flipsR = 0;
        for(int i = 0; i < n; i++){
            for(int j = 0; j < m/2; j++){
                if(grid[i][j] != grid[i][m-j-1]){
                    flipsC++;
                }
            }
        }
        for(int i = 0; i < n/2; i++){
            for(int j = 0; j < m; j++){
                if(grid[i][j] != grid[n-i-1][j]){
                    flipsR++;
                }
            }
        }
        return Math.min(flipsC, flipsR);
    }
}