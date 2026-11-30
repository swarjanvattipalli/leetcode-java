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

        return f(grid, m-1, n-1, dp);
    }
}