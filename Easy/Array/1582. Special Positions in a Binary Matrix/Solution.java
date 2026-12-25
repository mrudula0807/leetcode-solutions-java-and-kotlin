class Solution {
    public int numSpecial(int[][] mat) {

        int m = mat.length;
        int n = mat[0].length;
        
        int[] rowCount = new int[m];
        int[] colCount = new int[n];

        for(int i = 0; i < m; i++){
            int rowSum = 0;

            for(int j = 0; j < n; j++){
                rowSum += mat[i][j];
            }

            rowCount[i] = rowSum;
        }

        for(int j = 0; j < n; j++){
            int colSum = 0;

            for(int i = 0; i < m; i++){
                colSum += mat[i][j];
            }

            colCount[j] = colSum;
        }

        int count = 0;

        for(int i = 0; i < m; i++){
            for(int j = 0; j < n; j++){
                if(mat[i][j] == 1 && rowCount[i] == 1 && colCount[j] == 1){
                    count++;
                }
            }
        }

        return count;
    }
}
