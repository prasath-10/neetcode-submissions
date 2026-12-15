class Solution {
    public int[][] generateMatrix(int n) {
        int [][] matrix = new int [n][n];
        int top = 0  , left = 0 ,  right = n - 1 , bot = n - 1;
        int j = 1;
        while(top <= bot && left <= right && j <= n * n) {
            for(int i = left ; i <= right ; i++)
            {
                matrix[top][i] = j++;
            }
            top++;
            for(int i = top ; i <= bot ; i++)
            {
                matrix[i][right] = j++;
            }
            right--;
            if(top <= bot){
                for(int  i = right ; i >= left ; i--){
                    matrix[bot][i] = j++;
                }
                bot--;
            }
           
            if(left <= right){
                for(int i = bot ; i >= top ; i--){
                    matrix[i][left] = j++;
                }
                left++;
            }
        }
        return matrix;
        
    }
}