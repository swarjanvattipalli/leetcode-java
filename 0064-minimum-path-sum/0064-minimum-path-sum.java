class Solution {
    int f(int[][] grid, int m, int n, int dp[][]){
        if(m == 0 && n == 0)
            return grid[m][n];

        if(m < 0 || n < 0)
            return 99999;

        if(dp[m][n] != -1)
            return dp[m][n];
        
        int up = grid[m][n] + f(grid, m-1, n, dp);
        int left = grid[m][n] + f(grid, m, n-1, dp);

        return dp[m][n] = Math.min(up, left);
    }

    public int minPathSum(int[][] grid) {

        int m = grid.length;
        int n = grid[0].length;
        int[][] dp = new int[m][n];

        for(int[] i: dp){
            Arrays.fill(i, -1);
        }

        dp[0][0] = grid[0][0];
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(i == 0 && j == 0)
                    continue;
                
                int up = grid[i][j];
                int left = grid[i][j];
                if(i > 0){
                    up += dp[i-1][j];
                }else{
                    up = Integer.MAX_VALUE;
                }

                if(j > 0){
                    left += dp[i][j-1];
                }else{
                    left = Integer.MAX_VALUE;
                }

                dp[i][j] = Math.min(up, left);
            }
        }

        return dp[m-1][n-1];

        // return f(grid, m-1, n-1, dp);
    }
}