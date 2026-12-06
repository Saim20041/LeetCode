class Solution {
    public int minFlips(int[][] grid) {
        int m = grid.length, n = grid[0].length;
        int rowFlips = 0, colFlips = 0;

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
        
                if (j < n / 2 && grid[i][j] != grid[i][n - 1 - j]) rowFlips++;
               
                if (i < m / 2 && grid[i][j] != grid[m - 1 - i][j]) colFlips++;
            }
        }
        return Math.min(rowFlips, colFlips);
    }
}