class Solution {
    public int[][] differenceOfDistinctValues(int[][] grid) {
        int res[][] = new int[grid.length][grid[0].length];
        for(int i = 0; i < grid.length; i++){
            for(int j = 0; j < grid[0].length; j++){
                res[i][j] = helper(i, j, grid);
            }
        }
        return res;
    }
    public int helper(int i, int j, int grid[][]){
        HashSet<Integer> leftAbove= new HashSet<>();
        HashSet<Integer> rightBottom = new HashSet<>();
        int x = i-1;
        int y = j-1;
        while(x >= 0 && y >= 0){        
            leftAbove.add(grid[x--][y--]);
        }
        x = i+1;
        y = j+1;
        while(x < grid.length && y < grid[0].length){
            rightBottom.add(grid[x++][y++]);
        }
        return Math.abs(leftAbove.size() - rightBottom.size());
    }
}