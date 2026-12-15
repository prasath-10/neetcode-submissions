class Solution {
    public void rotate(int[][] matrix) {
        int rol = matrix.length;
        int col = matrix[0] .length;
        for(int  i = 0 ; i < rol ; i++)
        {
            for(int  j = i + 1; j < col ; j++)
            {
                int temp = matrix[i][j];
                matrix[i][j] = matrix[j][i];
                matrix[j][i] = temp;
            }
        }
        for(int  i = 0 ; i < rol ; i++)
        {
            for(int j =0 ; j < col /2 ; j++)
            {
                int temp = matrix[i][j];
                matrix[i][j] = matrix[i][rol - 1 - j];
                matrix[i][rol - 1 - j]  = temp;
            }
        }
    }
}