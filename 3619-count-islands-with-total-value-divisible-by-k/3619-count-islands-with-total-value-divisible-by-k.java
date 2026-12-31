import java.util.*;

class Solution {
    public int countIslands(int[][] grid, int k) {
        int total = 0;

        int m = grid.length;
        int n = grid[0].length;

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {

                if (grid[i][j] > 0) {
                    long sum = dfs(i, j, grid);

                    if (sum % k == 0) {
                        total++;
                    }
                }
            }
        }

        return total;
    }

    private long dfs(int r, int c, int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;

        Deque<int[]> stack = new ArrayDeque<>();

        // Store row, column and original value
        stack.push(new int[] { r, c, grid[r][c] });
        grid[r][c] = 0;

        long sum = 0;

        int[][] directions = {
                { 1, 0 }, { -1, 0 },
                { 0, 1 }, { 0, -1 }
        };

        while (!stack.isEmpty()) {

            int[] curr = stack.pop();

            int i = curr[0];
            int j = curr[1];

            sum += curr[2];

            for (int[] d : directions) {
                int ni = i + d[0];
                int nj = j + d[1];

                if (ni >= 0 && nj >= 0 && ni < m && nj < n
                        && grid[ni][nj] > 0) {

                    stack.push(new int[] { ni, nj, grid[ni][nj] });

                    grid[ni][nj] = 0;
                }
            }
        }

        return sum;
    }
}