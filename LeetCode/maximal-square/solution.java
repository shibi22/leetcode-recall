class Solution {
    public int maximalSquare(char[][] matrix) {
       int result = 0;
       int[][] dp = new int[matrix.length][matrix[0].length];

       for(int i = 0; i < matrix.length; i++){
         for(int j = 0; j < matrix[0].length; j++){
            if(matrix[i][j] == '1' ){
                if(i == 0 || j == 0){
                    dp[i][j] = 1;
                }
                else{
                     dp[i][j] = 1 + Math.min(dp[i-1][j-1], Math.min(dp[i-1][j] , dp[i][j-1]));
                }
               
            }
             result = Math.max(result,dp[i][j]);
         }
       }

       return result * result;  
    }
}