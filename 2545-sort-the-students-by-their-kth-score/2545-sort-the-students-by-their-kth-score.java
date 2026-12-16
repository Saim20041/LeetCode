class Solution {
    public int[][] sortTheStudents(int[][] score, int k) {
        int n = score.length;
        Integer indices[] = new Integer[n];
        for(int i = 0; i < n; i++){
            indices[i] = i;
        }
        int kthColumn[] = new int[n];
        for(int i = 0; i < n; i++){
            kthColumn[i] = score[i][k]; 
        }
        Arrays.sort(indices, (a,b) -> Integer.compare(kthColumn[b], kthColumn[a]));
        int result[][] = new int[n][score[0].length];
        for(int i = 0; i < n; i++){
            for(int j = 0; j < score[0].length; j++){
                result[i][j] = score[indices[i]][j];
            }
        } 
        return result;

    }
}