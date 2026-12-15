class Solution {
    public int[][] findFarmland(int[][] land) {
        List<List<Integer>> result = new ArrayList<>();
        int index = 0;
        for(int i = 0; i < land.length; i++){
            for(int j = 0; j < land[0].length; j++){
                if(land[i][j] == 1){
                    List<Integer> curr = new ArrayList<>();
                    curr.add(i);
                    curr.add(j);
                    int endPoint[] = findCorner(i, j, land);
                    curr.add(endPoint[0]);
                    curr.add(endPoint[1]);
                    result.add(curr);
                }
            }
        }
        int ans[][] = new int[result.size()][4];
        for(int i = 0; i < ans.length; i++){
            for(int j = 0; j < 4; j++){
                ans[i][j] = result.get(i).get(j);
            }
        }
        return ans;
        
    }
    public int[] findCorner(int i, int j, int land[][]){
        int x = i;
        int y = j;
        while(x+1 < land.length && land[x+1][y] == 1){
            x++;
        }
        while(y+1 < land[0].length && land[x][y+1] == 1){
            y++;
        }
        for(int k = i; k <= x; k++){
            for(int l = j; l <= y; l++){
                land[k][l] = 0;
            }
        }
        return new int[]{x, y};
    }
}